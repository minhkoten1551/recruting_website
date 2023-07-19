package com.internship.jobportal.service.impl;

import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.repository.ApplicationRepository;
import com.internship.jobportal.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Primary
@Service
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository applicationRepository;

    @Override
    public Application createApplication (Application application) {
        return applicationRepository.save(application);
    }
    @Override
    public Application getApplicationById(Long id) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Application not found with id: " + id)
                );
        return application;
    }
}
