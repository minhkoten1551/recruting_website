package com.internship.jobportal.service.impl;

import static com.internship.jobportal.utils.UniqueFileNameGenerator.generateUniqueFileName;
import static com.internship.jobportal.utils.UniqueFileNameGenerator.getFileExtension;
import static com.internship.jobportal.utils.UniqueFileNameGenerator.getOriginalFileName;

import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageException;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.exception.FileFormatException;
import com.internship.jobportal.exception.FileSizeLimitExceededException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.ResumeMapper;
import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.service.ResumeService;
import com.internship.jobportal.utils.FileNameAwareByteArrayResource;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Primary
@RequiredArgsConstructor
@Service
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final ResumeMapper resumeMapper = ResumeMapper.INSTANCE;
    private final Storage firebaseStorage;

    @Value("${firebase.bucket-name}")
    private String bucketName;

    public ResumeDto saveResume(MultipartFile file) throws IOException {
        long fileSizeLimit = 10 * 1024 * 1024; // 10MB
        if (file.getSize() > fileSizeLimit) {
            throw new FileSizeLimitExceededException(
                "File size limit exceeded. File size must be less than 10MB.");
        }

        String originalFilename = file.getOriginalFilename();
        String uniqueFilename = generateUniqueFileName(originalFilename);
        String fileFormat = getFileExtension(uniqueFilename);

        if (!isSupportedFileFormat(fileFormat)) {
            throw new FileFormatException("Unsupported file format: " + fileFormat);
        }

        // Upload the file to Firebase Cloud Storage
        String firebasePath = "documents/resumes/" + uniqueFilename;
        BlobId blobId = BlobId.of(bucketName, firebasePath);
        BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
        firebaseStorage.create(blobInfo, file.getBytes());

        // Save resume details in the database
        Resume resume = new Resume();
        resume.setFileName(originalFilename);
        resume.setFileUrl(firebasePath);
        resume.setFileFormat(fileFormat);
        resume.setUploadDate(LocalDate.now());
        // TODO: Replace this with the current user's id once authentication is implemented
        resume.setCandidateProfileId(1L);
        Resume savedResume = resumeRepository.save(resume);

        ResumeDto resumeDto = resumeMapper.toResumeDto(savedResume);
        resumeDto.setViewUrl("/resumes/" + savedResume.getId() + "/view");
        return resumeDto;
    }

    public ResumeDto getResumeById(Long id) {
        Resume resume = resumeRepository.findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Resume not found with id: %s".formatted(id))
            );

        ResumeDto resumeDto = resumeMapper.toResumeDto(resume);
        String viewUrl = "/resumes/" + id + "/view";
        resumeDto.setFileUrl(getOriginalFileName(resume.getFileUrl()));
        resumeDto.setViewUrl(viewUrl);
        return resumeDto;
    }

    @Override
    public List<ResumeDto> getResumesByCandidateId(Long id, int page, int size) {
        List<ResumeDto> resumeDtos = resumeRepository.findByCandidateId(id)
            .stream()
            .map(resume -> {
                String viewUrl = "/resumes/" + resume.getId() + "/view";
                ResumeDto resumeDto = resumeMapper.toResumeDto(resume);
                resumeDto.setFileUrl(getOriginalFileName(resume.getFileUrl()));
                resumeDto.setViewUrl(viewUrl);
                return resumeDto;
            })
            .collect(Collectors.toList());

        return resumeDtos;
    }

    public List<ResumeDto> getResumes(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Resume> resumePage = resumeRepository.findAll(pageable);

        List<ResumeDto> resumeDtoList = resumePage.getContent()
            .stream()
            .map(resume -> {
                String viewUrl = "/resumes/" + resume.getId() + "/view";
                ResumeDto resumeDto = resumeMapper.toResumeDto(resume);
                resumeDto.setFileUrl(getOriginalFileName(resume.getFileUrl()));
                resumeDto.setViewUrl(viewUrl);
                return resumeDto;
            })
            .collect(Collectors.toList());

        return resumeDtoList;
    }


    public Resource getResumeAsResource(Long id) {
        Resume resume = resumeRepository.findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Resume not found with id: %s".formatted(id)));

        // Get the file content from Firebase Cloud Storage
        BlobId blobId = BlobId.of(bucketName, resume.getFileUrl());
        BlobInfo blob = firebaseStorage.get(blobId);

        if (blob == null) {
            throw new ResourceNotFoundException("Resume file not found in cloud for id: " + id);
        }

        byte[] fileContent = firebaseStorage.readAllBytes(blobId);
        FileNameAwareByteArrayResource resource = new FileNameAwareByteArrayResource(
            fileContent,
            resume.getFileName()
        );

        return resource;
    }


    @Override
    public boolean deleteResumeById(Long id) {
        Optional<Resume> optionalResume = resumeRepository.findById(id);
        if (optionalResume.isEmpty()) {
            throw new ResourceNotFoundException("Resume not found with id: %s".formatted(id));
        }

        Resume resume = optionalResume.get();
        String firebasePath = resume.getFileUrl();
        // Delete the file from Firebase Cloud Storage
        BlobId blobId = BlobId.of(bucketName, firebasePath);
        try {
            firebaseStorage.delete(blobId);
        } catch (StorageException e) {
            throw new ResourceNotFoundException(
                "Resume file not found in cloud for id: " + id);
        }

        resumeRepository.delete(resume);
        return true;
    }

    @Override
    public ResumeDto getId(Long resumeId) {
        Resume resume = resumeRepository.findById(resumeId)
            .orElseThrow(() -> new ResourceNotFoundException("Resume not found with id: " + resumeId));

        ResumeDto resumeDto = resumeMapper.toResumeDto(resume);

        String viewUrl = "/resumes/" + resume.getId() + "/view";
        resumeDto.setFileUrl(getOriginalFileName(resume.getFileUrl()));
        resumeDto.setViewUrl(viewUrl);

        return resumeDto;
    }

//    @Override
//    public ResumeDto getId(Long resumeId) {
//        return resumeMapper.toResumeDto(resume);
//    }

    private boolean isSupportedFileFormat(String fileFormat) {
        List<String> supportedFormats = Arrays.asList(".pdf");
        return supportedFormats.contains(fileFormat.toLowerCase());
    }
}
