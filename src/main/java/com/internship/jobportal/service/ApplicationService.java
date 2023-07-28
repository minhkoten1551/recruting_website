package com.internship.jobportal.service;


import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationStatusRequest;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import org.springframework.stereotype.Service;


@Service
public interface ApplicationService {

    ResponseTemplate<ApplicationResponse> getApplicationById(Long id);
    ResponseTemplate<ApplicationResponse> createApplication(ApplicationRequest request);

    ResponseTemplate<ApplicationResponse> updateApplicationStatus(Long id, ApplicationStatusRequest status);

    void deleteApplication(Long id);
}