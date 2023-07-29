package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.service.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Operation(
        summary = "Get JobPost",
        description = "This endpoint is used for getting an existing job post"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Successfully find JobPost"
    )
    @ApiResponse(
        responseCode = "404",
        description = "Unknown id"
    )

    @GetMapping(path = "/jobpost/{jobPostId}")
    public ResponseEntity<ResponseTemplate<ApplicationResponse>> getJobPost(@PathVariable long jobPostId){
        return ResponseEntity.status(HttpStatus.FOUND)
            .body(applicationService.findPost(jobPostId));
    }
    @Operation(
        summary = "Get Resume",
        description = "This endpoint is used for getting an existing Resume"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Successfully find Resume"
    )
    @ApiResponse(
        responseCode = "404",
        description = "Unknown id"
    )

    @GetMapping(path = "/resume/{resumeId}")
    public ResponseEntity<ResponseTemplate<ApplicationResponse>> getResume(@PathVariable long resumeId) {
        return ResponseEntity.status(HttpStatus.FOUND)
            .body(applicationService.findResume(resumeId));
    }

}
