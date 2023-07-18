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
public interface ApplicationService {
    Application createApplication (Application application);
    Application getApplicationById(Long id);
}
