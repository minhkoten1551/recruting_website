package com.internship.jobportal.controller;

import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.resume.ResumeDto;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.model.User;
import com.internship.jobportal.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.Range;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/v1/resumes")
@Tags(value = {
        @Tag(name = "Resume API", description = "API serves resume-related functionalities: upload, download, view, delete, etc.")
})
@ApiResponses(value = {
        @ApiResponse(responseCode = "401", description = "You are not authorized to view the resource",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
        @ApiResponse(responseCode = "403", description = "Accessing the resource you were trying to reach is forbidden",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
})
@Validated
public class ResumeController {

    private final ResumeService resumeService;

    @Autowired
    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @Operation(summary = "Get resume by ID", description = "Retrieve a resume by its ID, the data field of the response contains ResumeDto object",
            parameters = @Parameter(name = "id", description = "ID of the resume to be retrieved", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Resume retrieved",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResumeDto.class))),
                    @ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ResponseTemplate<ResumeDto>> getResumeById(@PathVariable Long id) {
        ResponseTemplate<ResumeDto> resumeDto = resumeService.getResumeById(id);
        return ResponseEntity.ok(resumeDto);
    }

//	@Operation(summary = "Get all resumes", description = "Retrieve a list of all resumes",
//		responses = {
//			@ApiResponse(responseCode = "200", description = "Successfully retrieved resumes, the data field of the response contains a list of ResumeDto object", content = {
//				@Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseTemplate.class)),
//			})
//		}
//	)
//	@GetMapping
//	public ResponseEntity<PaginatedResponseTemplate<List<ResumeDto>>> getAllResumes(
//		@Valid @RequestBody PaginationDto paginationDto
////			@RequestParam(defaultValue = "1") @Min(1) @Max(10000) int page,
////		@RequestParam(defaultValue = "10") @Min(1) @Max(50) int size
//	) {
//
//		var resumes = resumeService.getResumes(paginationDto.getPage(), paginationDto.getSize());
////		var resumes = resumeService.getResumes(page, size);
//		return ResponseEntity.ok(resumes);
//	}

    @Operation(summary = "Get all resumes of a candidate", description = "Retrieve a list of resumes of a candidate",
            parameters = @Parameter(name = "candidateId", description = "ID of the candidate whose resumes are to be retrieved", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Successfully retrieved resumes of a candidate, the data field of the response contains a list ResumeDto object", content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseTemplate.class)),
                    })
            }
    )
    @PreAuthorize("hasRole('CANDIDATE')")
    @GetMapping
    public ResponseEntity<PaginatedResponseTemplate<List<ResumeDto>>> getAllResumesOfUser(
            @RequestParam(defaultValue = "1") @Range(min = 1, max = 10) int page,
            @RequestParam(defaultValue = "10") @Range(min = 1, max = 50) int size,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        var candidate = (User) userDetails;
        PaginatedResponseTemplate<List<ResumeDto>> resumes = resumeService.getResumesByCandidateId(
                candidate.getId(), page, size);
        return ResponseEntity.ok(resumes);
    }

    @Operation(
            summary = "Upload a resume",
            description = "Upload a resume as a PDF file",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Resume created",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResumeDto.class))),
                    @ApiResponse(responseCode = "400", description = "Bad request",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
                    @ApiResponse(responseCode = "409", description = "Resume already exists", content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)),
                    }),
                    @ApiResponse(responseCode = "415", description = "Unsupported media type",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
                    @ApiResponse(responseCode = "413", description = "Request payload too large",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),

            }
    )
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseTemplate<ResumeDto>> saveResume(
            @RequestPart(name = "file") MultipartFile file,
            @RequestPart(name = "resumeName") @Size(
                    max = 50, message = "Resume name must be less than 50 characters")
            String resumeName,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        if (file.isEmpty() || resumeName.isEmpty()) {
            throw new IllegalArgumentException("File and resume name cannot be empty");
        }
        ResponseTemplate<ResumeDto> savedResume = resumeService.saveResume(file, resumeName, (User) userDetails);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedResume);
    }

    @Operation(summary = "Update a resume", description = "Update a resume by its ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Resume updated",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResumeDto.class))),
                    @ApiResponse(responseCode = "400", description = "Bad request",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
                    @ApiResponse(responseCode = "404", description = "Resume not found",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
                    @ApiResponse(responseCode = "415", description = "Unsupported media type",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
                    @ApiResponse(responseCode = "413", description = "Request payload too large",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
            }
    )
    @PreAuthorize("hasRole('CANDIDATE')")
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseTemplate<ResumeDto>> updateResume(
            @PathVariable Long id,
            @RequestPart(name = "file", required = false) MultipartFile file,
            @RequestPart(name = "resumeName", required = false) @Size(
                    max = 50,
                    message = "Resume name must be less than 50 characters"
            ) String resumeName
    ) {

        if (file == null && resumeName == null) {
            throw new IllegalArgumentException("File and resume name cannot be both null");
        }
        ResponseTemplate<ResumeDto> updatedResume = resumeService.updateResume(id, file,
                resumeName);
        return ResponseEntity.ok(updatedResume);
    }

    @Operation(summary = "View a resume", description = "View a resume as a PDF file",
            parameters = @Parameter(name = "id", description = "ID of the resume to be viewed", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Resume retrieved", content = {
                            @Content(mediaType = "application/pdf", schema = @Schema(implementation = String.class, format = "binary")),
                    }),
                    @ApiResponse(responseCode = "404", description = "Resume not found",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
            }
    )
    @GetMapping("/{id}/view")
    public ResponseEntity<Resource> viewResume(@PathVariable Long id) {
        Resource resource = resumeService.getResumeAsResource(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(
                ContentDisposition
                        .inline()
                        .filename(resource.getFilename())
                        .build()
        );

        return ResponseEntity.ok()
                .headers(headers)
                .body(resource);
    }

    @Operation(summary = "Download a resume", description = "Download a resume as a PDF file",
            parameters = @Parameter(name = "id", description = "ID of the resume to be downloaded", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Resume downloaded", content = {
                            @Content(mediaType = "application/pdf"),
                    }),
                    @ApiResponse(responseCode = "404", description = "Resume not found",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
            }
    )
    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadResume(@PathVariable Long id) {
        Resource resource = resumeService.getResumeAsResource(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(
                ContentDisposition
                        .attachment()
                        .filename(Objects.requireNonNull(resource.getFilename()))
                        .build()
        );

        return ResponseEntity.ok()
                .headers(headers)
                .body(resource);
    }

    @Operation(summary = "Delete a resume", description = "Delete a resume by its ID",
            parameters = @Parameter(name = "id", description = "ID of the resume to be deleted", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Resume deleted"),
                    @ApiResponse(responseCode = "404", description = "Resume not found",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))}
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResumeById(@PathVariable Long id) {
        boolean isDeleted = resumeService.deleteResumeById(id);

        if (isDeleted) {
            String successMessage = "Resume deleted successfully";
            return ResponseEntity.ok(successMessage);
        } else {
            String errorMessage = "Resume could not be deleted with id: %s".formatted(id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
        }
    }
}
