package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.application.ApplicationResponse;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.repository.ApplicationRepository;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.service.ApplicationService;
import com.internship.jobportal.service.JobPostService;
import com.internship.jobportal.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobPostService jobPostService;
    private final ResumeService resumeService;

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


    private static ApplicationResponse from(Application application){
        return new ApplicationResponse(
                application.getJobPost(),
                application.getResume()
        );
    }
    @Override
    public ApplicationDto createApplication(Long resumeId, Long jobPostId) {
        ResponseTemplate<JobPostResponse> jobPost = jobPostService.getJobPostById(jobPostId);
        ResponseTemplate<ResumeDto> resume = resumeService.getResumeById(resumeId);
        Application application = new Application(jobPost.getData(), resume.getData());
        application = applicationRepository.save(application);
        return new ApplicationDto(application.getId(), resume.getData().getId(), jobPost.getData().getId());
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
