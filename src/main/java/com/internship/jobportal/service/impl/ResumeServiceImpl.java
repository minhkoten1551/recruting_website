package com.internship.jobportal.service.impl;

import static com.internship.jobportal.utils.FileFormatValidator.isSupportedResumeFormat;
import static com.internship.jobportal.utils.UniqueFileNameGenerator.generateUniqueFileName;
import static com.internship.jobportal.utils.UniqueFileNameGenerator.getFileExtension;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.exception.FileFormatException;
import com.internship.jobportal.exception.FileSizeLimitExceededException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.ResumeMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.repository.ProfileRepository;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.service.FirebaseService;
import com.internship.jobportal.service.ResumeService;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@Primary
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

	// 10MB
	public static final long FILE_SIZE_LIMIT = 10 * 1024 * 1024; // 10MB
	private static final String FIREBASE_FOLDER = "documents/resumes/";

	private final ResumeRepository resumeRepository;
	private final ResumeMapper resumeMapper = ResumeMapper.INSTANCE;
	private final FirebaseService firebaseService;
	private final ProfileRepository profileRepository;


	/**
	 * This method is used to uploads a resume to Firebase Cloud Storage and saves the resume
	 * details in the database
	 *
	 * @param file       The resume file
	 * @param resumeName The name of the resume
	 * @return A ResponseTemplate containing the resume details
	 * @throws FileSizeLimitExceededException If the file size exceeds the limit
	 * @throws FileFormatException           If the file format is not supported
	 * @throws ResourceNotFoundException     If the current user is not found
	 */
	@Override
	public ResponseTemplate<ResumeDto> saveResume(MultipartFile file, String resumeName) {
		if (file.getSize() > FILE_SIZE_LIMIT) {
			throw new FileSizeLimitExceededException(
				"File size limit exceeded. File size must be less than 10MB.");
		}

		String originalFilename = file.getOriginalFilename();
		String uniqueFilename = generateUniqueFileName(originalFilename);
		String fileFormat = getFileExtension(uniqueFilename);

		if (!isSupportedResumeFormat(fileFormat)) {
			throw new FileFormatException("Unsupported file format: " + fileFormat);
		}

		// Upload the file to Firebase Cloud Storage
		String firebasePath = FIREBASE_FOLDER + uniqueFilename;
		firebaseService.uploadFile(file, firebasePath);

		// Save resume details in the database
		Resume resume = new Resume();
		resume.setResumeName(resumeName.trim());
		resume.setFileName(originalFilename);
		resume.setFilePath(firebasePath);
		resume.setFileFormat(fileFormat);
		resume.setCreatedDate(LocalDateTime.now());
		resume.setUpdatedDate(LocalDateTime.now());
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = ((User) auth.getPrincipal());
		resume.setCandidateProfile(profileRepository.getReferenceById(user.getId()));
		Resume savedResume = resumeRepository.save(resume);

		ResumeDto resumeDto = resumeMapper.toResumeDto(savedResume);
		resumeDto.setViewUrl(firebaseService.generateDownloadUrl(savedResume.getFilePath()));

		return ResponseTemplate.<ResumeDto>builder()
			.code(HttpStatus.CREATED.value())
			.messages("Resume uploaded successfully")
			.data(resumeDto)
			.build();
	}

	/**
	 * This method is used to update a resume in Firebase Cloud Storage and the database
	 *
	 * @param id         The id of the resume to be updated
	 * @param file       The resume file
	 * @param resumeName The name of the resume
	 * @return A ResponseTemplate containing the resume details
	 * @throws FileSizeLimitExceededException If the file size exceeds the limit
	 * @throws FileFormatException           If the file format is not supported
	 * @throws ResourceNotFoundException     If the resume is not found
	 */
	@Override
	public ResponseTemplate<ResumeDto> updateResume(Long id, MultipartFile file, String resumeName) {
		Resume resume = resumeRepository.findById(id)
			.orElseThrow(
				() -> new ResourceNotFoundException("Resume not found with id: %s".formatted(id))
			);

		if (resumeName != null && !resumeName.isEmpty()) {
			resume.setResumeName(resumeName.trim());
		}

		if (file != null && !file.isEmpty()) {
			if (file.getSize() > FILE_SIZE_LIMIT) {
				throw new FileSizeLimitExceededException(
					"File size limit exceeded. File size must be less than 10MB.");
			}

			String originalFilename = file.getOriginalFilename();
			String uniqueFilename = generateUniqueFileName(originalFilename);
			String fileFormat = getFileExtension(uniqueFilename);

			if (!isSupportedResumeFormat(fileFormat)) {
				throw new FileFormatException("Unsupported file format: " + fileFormat);
			}

			// Upload the file to Firebase Cloud Storage
			String firebasePath = FIREBASE_FOLDER + uniqueFilename;
			firebaseService.uploadFile(file, firebasePath);

			resume.setFileName(originalFilename);
			resume.setFilePath(firebasePath);
			resume.setFileFormat(fileFormat);
		}

		resume.setUpdatedDate(LocalDateTime.now());
		Resume updatedResume = resumeRepository.save(resume);

		ResumeDto resumeDto = resumeMapper.toResumeDto(updatedResume);
		resumeDto.setViewUrl(firebaseService.generateDownloadUrl(updatedResume.getFilePath()));

		return ResponseTemplate.<ResumeDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Resume updated successfully")
			.data(resumeDto)
			.build();
	}

	/**
	 * This method is used to get the details of a resume
	 *
	 * @param id         The id of the resume to be updated
	 * @return A ResponseTemplate containing the resume details
	 * @throws ResourceNotFoundException     If the resume is not found
	 */
	@Override
	public ResponseTemplate<ResumeDto> getResumeById(Long id) {
		Resume resume = resumeRepository.findById(id)
			.orElseThrow(
				() -> new ResourceNotFoundException("Resume not found with id: %s".formatted(id))
			);

		ResumeDto resumeDto = resumeMapper.toResumeDto(resume);
//		String viewUrl = "/resumes/" + id + "/view";
		resumeDto.setViewUrl(firebaseService.generateDownloadUrl(resume.getFilePath()));

		return ResponseTemplate.<ResumeDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Resume retrieved successfully")
			.data(resumeDto)
			.build();
	}

	/**
	 * This method is used to get all the resumes of a candidate
	 *
	 * @param id         The id of the resume to be updated
	 * @return A ResponseTemplate containing the resume details
	 * @throws ResourceNotFoundException     If the resume is not found
	 */
	@Override
	public PaginatedResponseTemplate<List<ResumeDto>> getResumesByCandidateId(Long id, int page,
		int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		Page<Resume> resumePage = resumeRepository.findLatestResumesByCandidateId(
			id, pageable);

		List<ResumeDto> resumeDtoList = resumePage
			.stream()
			.map(resume -> {
//				String viewUrl = "/resumes/" + resume.getId() + "/view";
				ResumeDto resumeDto = resumeMapper.toResumeDto(resume);
				resumeDto.setViewUrl(firebaseService.generateDownloadUrl(resume.getFilePath()));
				return resumeDto;
			})
			.collect(Collectors.toList());

		return PaginatedResponseTemplate.<List<ResumeDto>>builder()
			.code(HttpStatus.OK.value())
			.message("Resumes retrieved successfully")
			.totalElements(resumePage.getTotalElements())
			.pageNumber(page)
			.pageSize(size)
			.totalPages(resumePage.getTotalPages())
			.data(resumeDtoList)
			.build();
	}

	/**
	 * This method is used to get all the resumes
	 *
	 * @param page The page number
	 * @param size The page size
	 * @return A ResponseTemplate containing the resume details
	 */
	@Override
	public PaginatedResponseTemplate<List<ResumeDto>> getResumes(int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		Page<Resume> resumePage = resumeRepository.findAll(pageable);

		List<ResumeDto> resumeDtoList = resumePage.getContent()
			.stream()
			.map(resume -> {
				String viewUrl = "/resumes/" + resume.getId() + "/view";
				ResumeDto resumeDto = resumeMapper.toResumeDto(resume);
				resumeDto.setViewUrl(viewUrl);
				return resumeDto;
			})
			.collect(Collectors.toList());

		return PaginatedResponseTemplate.<List<ResumeDto>>builder()
			.code(200)
			.message("Resumes retrieved successfully")
			.totalElements(resumePage.getTotalElements())
			.pageNumber(page)
			.pageSize(size)
			.totalPages(resumePage.getTotalPages())
			.data(resumeDtoList)
			.build();
	}

	/**
	 * This method is used to get the content of a resume from Firebase Cloud Storage
	 * @param id: The id of the resume
	 * @return A Resource containing the resume content
	 * @throws ResourceNotFoundException If the resume with the given id is not found
	 */
	@Override
	public Resource getResumeAsResource(Long id) {
		Resume resume = resumeRepository.findById(id)
			.orElseThrow(
				() -> new ResourceNotFoundException("Resume not found with id: %s".formatted(id)));

		return firebaseService.getFileAsResource(resume.getFilePath(), resume.getFileName());
	}

	/**
	 * This method is used to delete a resume from Firebase Cloud Storage and the database
	 * @param id: The id of the resume
	 * @return A boolean indicating whether the resume was deleted successfully
	 * @throws ResourceNotFoundException If the resume with the given id is not found
	 */
	@Override
	public boolean deleteResumeById(Long id) {
		Optional<Resume> optionalResume = resumeRepository.findById(id);
		if (optionalResume.isEmpty()) {
			throw new ResourceNotFoundException("Resume not found with id: %s".formatted(id));
		}

		Resume resume = optionalResume.get();
		String firebasePath = resume.getFilePath();

		firebaseService.deleteFile(firebasePath);
		resumeRepository.delete(resume);

		return true;
	}

	@Override
	public ResumeDto getId(Long resumeId) {
		Resume resume = resumeRepository.findById(resumeId)
			.orElseThrow(
				() -> new ResourceNotFoundException("Resume not found with id: " + resumeId));

		ResumeDto resumeDto = resumeMapper.toResumeDto(resume);

		String viewUrl = "/resumes/" + resume.getId() + "/view";
		resumeDto.setViewUrl(viewUrl);

		return resumeDto;
	}
}
