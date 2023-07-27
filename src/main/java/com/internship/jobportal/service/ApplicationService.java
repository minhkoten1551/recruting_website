package com.internship.jobportal.service;


import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationDto;
import org.springframework.stereotype.Service;


@Service
public interface ApplicationService {
    ResponseTemplate<ApplicationResponse> findPost(long id);
    ResponseTemplate<ApplicationResponse> findResume(long id);
    ResponseTemplate<ApplicationResponse> createApplication(ApplicationRequest request);
    ApplicationDto getApplicationById(Long id);

    //ApplicationDto createApplication(Long resumeId, Long jobPostId);
}