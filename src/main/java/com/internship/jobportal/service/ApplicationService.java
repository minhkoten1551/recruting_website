package com.internship.jobportal.service;

import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;

    @ResponseStatus(HttpStatus.NOT_FOUND)
    private static class NotFoundException extends RuntimeException{
        public NotFoundException(String message){
            super(message);
        }
    }

    @Autowired
    public ApplicationService (ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }
    public Application createApplication (Application application) {
        return applicationRepository.save(application);
    }
    public Application getApplicationById(Long id) {
        Optional<Application> optionalApplication = applicationRepository.findById(id);
        return optionalApplication.orElseThrow(() -> new NoSuchElementException("Application not found with id: " + id));
    }


}
