package com.internship.jobportal.controller;

import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.service.impl.ResumeServiceImpl;
import java.io.IOException;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

//@Profile("!deployment")
@RestController
@RequestMapping("/api/v1/resumes")
@RequiredArgsConstructor
public class ResumeController {
    private final ResumeServiceImpl resumeServiceImpl;


    @GetMapping("/{id}") // resumeId
    public ResponseEntity<ResumeDto> getResumeById(@PathVariable Long id) {
        ResumeDto resumeDto = resumeServiceImpl.getResumeById(id);
        return ResponseEntity.ok(resumeDto);
    }

    @GetMapping
    public ResponseEntity<List<ResumeDto>> getAllResumes(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<ResumeDto> resumes = resumeServiceImpl.getResumes(page, size);
        return ResponseEntity.ok(resumes);
    }

    @GetMapping("/candidate/{candidateId}/resumes")
    public ResponseEntity<List<ResumeDto>> getAllResumesOfUser(
        @PathVariable Long candidateId,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<ResumeDto> resumes = resumeServiceImpl.getResumesByCandidateId(candidateId, page,
            size);
        return ResponseEntity.ok(resumes);
    }

    @PostMapping
    public ResponseEntity<ResumeDto> saveResume(@RequestParam("file") MultipartFile file)
        throws IOException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File cannot be empty");
        }
        ResumeDto savedResume = resumeServiceImpl.saveResume(file);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedResume);
    }

    @GetMapping("/{id}/view")
    public ResponseEntity<Resource> viewResume(@PathVariable Long id) {
        Resource resource = resumeServiceImpl.getResumeAsResource(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(
            ContentDisposition
                .inline()
                .filename(resource.getFilename())
                .build()
        );

        return ResponseEntity.ok()
            .headers(headers)
            .body(resource);
    }


    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadResume(@PathVariable Long id) {
        Resource resource = resumeServiceImpl.getResumeAsResource(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(
            ContentDisposition
                .attachment()
                .filename(resource.getFilename())
                .build()
        );

        return ResponseEntity.ok()
            .headers(headers)
            .body(resource);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResumeById(@PathVariable Long id) {
        boolean isDeleted = resumeServiceImpl.deleteResumeById(id);

        if (isDeleted) {
            String successMessage = "Resume deleted successfully";
            return ResponseEntity.ok(successMessage);
        } else {
            String errorMessage = "Resume could not be deleted with id: %s".formatted(id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
        }
    }


}
