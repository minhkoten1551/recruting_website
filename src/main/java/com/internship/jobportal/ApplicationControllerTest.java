package com.internship.jobportal;

import com.internship.jobportal.controller.ApplicationController;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.application.ApplicationResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.service.ApplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
@SpringBootApplication
public class ApplicationControllerTest {

    @Mock
    private ApplicationService applicationService;

    @InjectMocks
    private ApplicationController applicationController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetJobPost_Success() {
        // Prepare test data
        long jobPostId = 1L;
        ApplicationResponse applicationResponse = new ApplicationResponse();

        // Mock the service method
        when(applicationService.findPost(anyLong())).thenReturn(ResponseTemplate.<ApplicationResponse>builder()
                .code(HttpStatus.OK.value())
                .messages(HttpStatus.OK.getReasonPhrase())
                .data(applicationResponse)
                .build());

        // Perform the test
        ResponseEntity<ResponseTemplate> response = applicationController.getJobPost(jobPostId);

        // Verify the results
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(applicationResponse, response.getBody().getData());
    }

    @Test
    public void testGetJobPost_ResourceNotFound() {
        // Prepare test data
        long jobPostId = 1L;

        // Mock the service method to throw ResourceNotFoundException
        when(applicationService.findPost(anyLong())).thenThrow(new ResourceNotFoundException("JobPost not found with id: " + jobPostId));

        // Perform the test
        ResponseEntity<ResponseTemplate> response = applicationController.getJobPost(jobPostId);

        // Verify the results
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("JobPost not found with id: 1", response.getBody().getMessages());
    }

    @Test
    public void testGetResume_Success() {
        // Prepare test data
        long resumeId = 1L;
        ApplicationResponse applicationResponse = new ApplicationResponse();

        // Mock the service method
        when(applicationService.findResume(anyLong())).thenReturn(ResponseTemplate.<ApplicationResponse>builder()
                .code(HttpStatus.OK.value())
                .messages(HttpStatus.OK.getReasonPhrase())
                .data(applicationResponse)
                .build());

        // Perform the test
        ResponseEntity<ResponseTemplate> response = applicationController.getResume(resumeId);

        // Verify the results
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(applicationResponse, response.getBody().getData());
    }

    @Test
    public void testGetResume_ResourceNotFound() {
        // Prepare test data
        long resumeId = 1L;

        // Mock the service method to throw ResourceNotFoundException
        when(applicationService.findResume(anyLong())).thenThrow(new ResourceNotFoundException("Resume not found with id: " + resumeId));

        // Perform the test
        ResponseEntity<ResponseTemplate> response = applicationController.getResume(resumeId);

        // Verify the results
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Resume not found with id: 1", response.getBody().getMessages());
    }
}


