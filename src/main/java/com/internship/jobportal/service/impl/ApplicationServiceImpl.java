package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.application.ApplicationResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.repository.ApplicationRepository;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository applicationRepository;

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



    @Autowired
    private final JobPostRepository jobPostRepository;

    @Autowired
    private final ResumeRepository resumeRepository;


    private static ApplicationResponse from(Application application){
        return new ApplicationResponse(
                application.getJobPost(),
                application.getResume()
        );
    }
}
