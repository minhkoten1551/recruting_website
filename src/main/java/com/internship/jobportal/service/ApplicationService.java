package com.internship.jobportal.service;


import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.application.ApplicationResponse;
import org.springframework.stereotype.Service;


@Service
public interface ApplicationService {
    ResponseTemplate<ApplicationResponse> findPost(long id);
    ResponseTemplate<ApplicationResponse> findResume(long id);

}
