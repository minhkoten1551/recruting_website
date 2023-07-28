package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationStatusRequest;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.service.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/applications")
@RequiredArgsConstructor
@Validated
@ApiResponses(value = {
	@ApiResponse(responseCode = "401", description = "You are not authorized to view the resource",
		content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
	@ApiResponse(responseCode = "403", description = "Accessing the resource you were trying to reach is forbidden",
		content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
})
public class ApplicationController {

	private ApplicationService applicationService;

	@Autowired
	public ApplicationController(ApplicationService applicationService) {
		this.applicationService = applicationService;
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get application by id", description = "Get application by id",
		responses = {
			@ApiResponse(responseCode = "200", description = "Successfully retrieved application by id, the data field of the response contains a ApplicationResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				}),
			@ApiResponse(responseCode = "404", description = "Application not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		})
	public ResponseEntity<ResponseTemplate<ApplicationResponse>> getApplicationById(
		@Parameter(description = "Id of the application to be obtained.", required = true)
		@PathVariable("id") Long id
	) {
		return ResponseEntity.ok(applicationService.getApplicationById(id));
	}

	@Operation(summary = "Create a new application", description = "Create a new application",
		responses = {
			@ApiResponse(responseCode = "400", description = "Invalid request body",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
			@ApiResponse(responseCode = "201", description = "Successfully created application, the data field of the response contains a ApplicationResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				})

		})
	@PostMapping("/apply")
	public ResponseEntity<ResponseTemplate<ApplicationResponse>> createApplication(
		@Valid @RequestBody ApplicationRequest request
	) {
		return ResponseEntity.ok(applicationService.createApplication(request));
	}

	@Operation(summary = "Update application status", description = "Update application status",
		responses = {
			@ApiResponse(
				responseCode = "200",
				description = "Successfully updated application status, the data field of the response contains a ApplicationResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				})
		})
	@PutMapping("/{id}")
	public ResponseEntity<ResponseTemplate<ApplicationResponse>> updateApplicationStatus(
		@Parameter(description = "Application ID", required = true) @PathVariable Long id,
		@RequestBody @Valid ApplicationStatusRequest status
	) {
		return ResponseEntity.ok(applicationService.updateApplicationStatus(id, status));
	}

	@Operation(summary = "Delete application", description = "Delete application",
		responses = {
			@ApiResponse(
				responseCode = "204",
				description = "Successfully deleted application",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				})
		})
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteApplication(
		@PathVariable Long id
	) {
		applicationService.deleteApplication(id);
		return ResponseEntity.ok("Successfully deleted application");
	}
}
