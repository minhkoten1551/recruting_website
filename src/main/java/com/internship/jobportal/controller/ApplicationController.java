package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.application.ApplicationResponse;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.service.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/applications")
@RequiredArgsConstructor
public class ApplicationController {
    private ApplicationService applicationService;

    @Operation(
            summary = "Get JobPost",
            description = "This endpoint is used for getting an existing job post"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully find JobPost"
    )
    @GetMapping(path = "/{jobPostId}")

    public ResponseEntity<ResponseTemplate<ApplicationResponse>> getJobPost(@PathVariable long jobPostId){
        return ResponseEntity.status(HttpStatus.CREATED)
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
    @GetMapping(path = "/{ResumeId}")
    public ResponseEntity<ResponseTemplate<ApplicationResponse>> getResume(@PathVariable long resumeId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(applicationService.findResume(resumeId));

    }
}
