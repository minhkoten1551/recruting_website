package com.internship.jobportal.service;


import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.application.ApplicationResponse;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.ApplicationMapper;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.repository.JobPostRepository;
import org.springframework.stereotype.Service;


@Service
public interface ApplicationService {
    ResponseTemplate<ApplicationResponse> findPost(long id);
    ResponseTemplate<ApplicationResponse> findResume(long id);
    ApplicationDto createApplication(Long resumeId, Long jobPostId);
    ApplicationDto getApplicationById(Long id);
}
