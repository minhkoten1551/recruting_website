package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.repository.ApplicationRepository;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.service.ApplicationService;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobPostRepository jobPostRepository;
    private final ResumeRepository resumeRepository;


    public ResponseTemplate<ApplicationResponse> findResume(long id){
        var find = from(
            applicationRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)))
        );
        return ResponseTemplate.<ApplicationResponse>builder()
            .code(HttpStatus.CREATED.value())
            .messages("Successfully found")
            .data(find)
            .build();
    }

    public ResponseTemplate<ApplicationResponse> findPost(long id){
        var findPost = from(
            applicationRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)))
        );
        return ResponseTemplate.<ApplicationResponse>builder()
            .code(HttpStatus.CREATED.value())
            .messages("Successfully found")
            .data(findPost)
            .build();
    }


    private ApplicationResponse from(Application application){
        return new ApplicationResponse(
            application.getId(),
            application.getJobPost().getId(),
            application.getResume().getId(), //getId
            application.getStatus()
        );
    }

    @Override
    public ResponseTemplate<ApplicationResponse> createApplication (ApplicationRequest request) {
        JobPost jobPost = jobPostRepository.getReferenceById(request.getJobPostId()); //.getId()

        Resume resume = resumeRepository.getReferenceById(request.getResumeId()); //.getId()

        Application application = new Application();

        application.setResume(resume);
        application.setJobPost(jobPost);
        application.setCreatedAt(LocalDateTime.now());
        application.setStatus(request.getStatus());


        applicationRepository.save(application);

        // TODO: add pagination and filter for this service
        ApplicationResponse applicationResponse  = new ApplicationResponse();

        applicationResponse.setJobPostId(request.getJobPostId());
        applicationResponse.setResumeId(request.getResumeId());
        applicationResponse.setStatus(request.getStatus());


        return ResponseTemplate.<ApplicationResponse>builder()
            .code(HttpStatus.CREATED.value())
            .messages("Created Successfully")
            .data(applicationResponse)
            .build();
    }

    @Override
    public ApplicationDto getApplicationById(Long id) {
        Application application = applicationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Application not found with id: %s".formatted(id)
            ));
        return new ApplicationDto(application.getId(),application.getResume().getId(),application.getJobPost().getId());
    }
}
