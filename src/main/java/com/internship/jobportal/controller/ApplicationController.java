package com.internship.jobportal.controller;

import com.google.rpc.context.AttributeContext;
import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationStatusRequest;
import com.internship.jobportal.dto.post.ApplicationStatusResponse;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.model.User;
import com.internship.jobportal.service.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Pattern.Flag;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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

	@Operation(summary = "Get all applications", description = "Get all applications",
		parameters = {
			@Parameter(name = "status", description = "Application status (NEW, REVIEWED, IN_PROGRESS, REJECTED, HIRED)"),
			@Parameter(name = "page", description = "Page number"),
			@Parameter(name = "size", description = "Number of items per page")
		},
		responses = {
			@ApiResponse(responseCode = "200", description = "Successfully retrieved applications, the data field of the response contains a list of ApplicationResponse instances",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseTemplate.class)),
				})
		})
	@GetMapping
	public ResponseEntity<PaginatedResponseTemplate<List<ApplicationResponse>>> getApplications(
		// application status
		@RequestParam(required = false)
		@Pattern(regexp = "NEW|REVIEWED|IN_PROGRESS|REJECTED|HIRED", flags = Flag.CASE_INSENSITIVE, message = "Invalid status value. Status must be one of 'NEW', 'REVIEWED', 'IN_PROGRESS', 'REJECTED', or 'HIRED'")
		String status,
		// pagination
		@RequestParam(defaultValue = "1") @Min(1) @Max(1000) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
		@AuthenticationPrincipal UserDetails userDetails
	) {
		if (userDetails.getAuthorities().contains("ADMIN")) {

		}
		return ResponseEntity.ok(applicationService.getApplications(status, page, size));
	}

	@Operation(summary = "Get application by id", description = "Get application by id",
		responses = {
			@ApiResponse(responseCode = "200", description = "Successfully retrieved application by id, the data field of the response contains a ApplicationResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				}),
			@ApiResponse(responseCode = "404", description = "Application not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		})
	@GetMapping("/{id}")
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
	public ResponseEntity<ResponseTemplate<ApplicationStatusResponse>> updateApplicationStatus(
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
	public ResponseEntity<ResponseTemplate<ApplicationResponse>> deleteApplication(
		@PathVariable Long id
	) {
		ResponseTemplate<ApplicationResponse> response = applicationService.deleteApplication(
			id);
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Get applications by candidate id", description = "Get applications by candidate id",
		parameters = {
			@Parameter(name = "candidateId", description = "Candidate ID", required = true),
			@Parameter(name = "title", description = "Resume title"),
			@Parameter(name = "status", description = "Application status (NEW, REVIEWED, IN_PROGRESS, REJECTED, HIRED)"),
			@Parameter(name = "page", description = "Page number"),
			@Parameter(name = "size", description = "Number of items per page")
		},
		responses = {
			@ApiResponse(responseCode = "200", description = "Successfully retrieved applications by candidate id, the data field of the response contains a PaginatedResponseTemplate object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseTemplate.class)),
				})
		})
	@GetMapping("/candidate/{candidateId}")
	public ResponseEntity<PaginatedResponseTemplate<List<ApplicationResponse>>> getApplicationsByCandidateId(
		@PathVariable Long candidateId,
		// Job post title
		@RequestParam(required = false)
		@Size(max = 100, message = "Title length must be less than or equal to 100 characters")
		String title,
		// Application status
		@RequestParam(required = false)
		@Pattern(regexp = "NEW|REVIEWED|IN_PROGRESS|REJECTED|HIRED", flags = Flag.CASE_INSENSITIVE, message = "Invalid status value. Status must be one of 'NEW', 'REVIEWED', 'IN_PROGRESS', 'REJECTED', or 'HIRED'")
		String status,
		// pagination
		@RequestParam(defaultValue = "1") @Min(1) @Max(1000) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(100) int size
	) {
		return ResponseEntity.ok(applicationService.getApplicationsByCandidateId(candidateId, title, status, page, size));
	}

	@Operation(summary = "Get applications by job post id", description = "Get applications by job post id",
		parameters = {
			@Parameter(name = "jobPostId", description = "Job post ID", required = true),
			@Parameter(name = "title", description = "Resume title"),
			@Parameter(name = "status", description = "Application status (NEW, REVIEWED, IN_PROGRESS, REJECTED, HIRED)"),
			@Parameter(name = "page", description = "Page number"),
			@Parameter(name = "size", description = "Number of items per page")
		},
		responses = {
			@ApiResponse(responseCode = "200", description = "Successfully retrieved applications by job post id, the data field of the response contains a PaginatedResponseTemplate object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseTemplate.class)),
				})
		})
	@GetMapping("/job-post/{jobPostId}")
	public ResponseEntity<PaginatedResponseTemplate<List<ApplicationResponse>>> getApplicationsByJobPostId(
		@PathVariable Long jobPostId,
		// Job post title
		@RequestParam(required = false)
		@Size(max = 100, message = "Title length must be less than or equal to 100 characters")
		String title,
		// Application status
		@RequestParam(required = false)
		@Pattern(regexp = "NEW|REVIEWED|IN_PROGRESS|REJECTED|HIRED", flags = Flag.CASE_INSENSITIVE, message = "Invalid status value. Status must be one of 'NEW', 'REVIEWED', 'IN_PROGRESS', 'REJECTED', or 'HIRED'")
		String status,
		// pagination
		@RequestParam(defaultValue = "1") @Min(1) @Max(1000) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(100) int size
	) {
		return ResponseEntity.ok(applicationService.getApplicationsByJobPostId(jobPostId, title, status, page, size));
	}
}
