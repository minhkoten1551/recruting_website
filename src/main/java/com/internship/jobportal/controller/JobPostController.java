package com.internship.jobportal.controller;

<<<<<<< HEAD
<<<<<<< HEAD
import com.internship.jobportal.service.JobPostService;
import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
=======
=======
import com.internship.jobportal.dto.ResponseTemplate;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.exception.IllegalArgumentException;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.service.JobPostService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;

import java.time.LocalDate;
<<<<<<< HEAD
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import org.springframework.beans.factory.annotation.Autowired;
=======
import java.time.LocalDateTime;
import java.util.ArrayList;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/job-posts")
@Tags(
	value = @Tag(
		name = "Job Post API",
		description = "API serves job post-related functionalities: create, update, delete, search, filter, etc."
	)
)
@ApiResponses(value = {
	@ApiResponse(responseCode = "401", description = "You are not authorized to view the resource",
		content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
	@ApiResponse(responseCode = "403", description = "Accessing the resource you were trying to reach is forbidden",
		content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
})
public class JobPostController {

<<<<<<< HEAD
    private final JobPostService jobPostService;
<<<<<<< HEAD

    @Autowired
    public JobPostController(JobPostService jobPostService) {
        this.jobPostService = jobPostService;
    }

    @GetMapping
    public ResponseEntity<List<JobPostResponseDto>> getJobPosts(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<JobPostResponseDto> jobPostResponseDtos = jobPostService.getJobPosts(page, size);
=======
    private final JobPostRepository jobPostRepository;
    private final JobPostMapper jobPostMapper;
=======
	private final JobPostService jobPostService;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef

	@Operation(summary = "Get all job posts", description = "Retrieve a list of all job posts",
		responses = {
			@ApiResponse(
				responseCode = "200",
				description = "Successfully retrieved job posts, the data field of the response contains a list of JobPostResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseTemplate.class)),
				})
		}
	)
	@GetMapping
	public ResponseEntity<PaginatedResponseTemplate<List<JobPostResponse>>> getJobPosts(
		@RequestParam(defaultValue = "1") @Min(1) @Max(1000) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(50) int size
	) {

<<<<<<< HEAD
    @GetMapping
    public ResponseEntity<List<JobPostResponse>> getJobPosts(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<JobPostResponse> jobPostResponseDtos = jobPostService.getJobPosts(page, size);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
		PaginatedResponseTemplate<List<JobPostResponse>> jobPostResponseDtoList = jobPostService.getJobPosts(
			page, size);
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef

		return ResponseEntity.ok(jobPostResponseDtoList);
	}

<<<<<<< HEAD
    @GetMapping("/{id}")
<<<<<<< HEAD
    public ResponseEntity<JobPostResponseDto> getJobPostById(@PathVariable Long id) {
        JobPostResponseDto jobPostResponseDto = jobPostService.getJobPostById(id);
=======
    public ResponseEntity<JobPostResponse> getJobPostById(@PathVariable Long id) {
        JobPostResponse jobPostResponseDto = jobPostService.getJobPostById(id);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        if (jobPostResponseDto != null) {
            return ResponseEntity.ok(jobPostResponseDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

<<<<<<< HEAD
    @GetMapping("/salary/{salary}")
    public ResponseEntity<JobPostResponseDto> getPostBySalary(@PathVariable Integer salary) {
        JobPostResponseDto jobPostResponseDto = jobPostService.postGetPostBySalary(salary);
        return ResponseEntity.ok(jobPostResponseDto);
    }

    @GetMapping("/salary/range")
    public ResponseEntity<List<JobPostResponseDto>> getPostBySalaryRange(@RequestParam(value = "minsalary", required = false) Integer minsalary,
                                                                @RequestParam(value = "maxsalary", required = false) Integer maxsalary) {
        List<JobPostResponseDto> jobPostResponseDtoList = jobPostService.getPostBySalaryRange(minsalary, maxsalary);
=======
    // @GetMapping("/salary/range")
    // public ResponseEntity<List<JobPostResponse>> getPostBySalaryRange(@RequestParam(value = "min", required = false) Integer minsalary,
    //                                                             @RequestParam(value = "max", required = false) Integer maxsalary) {
    //     List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostBySalaryRange(minsalary, maxsalary);
    //     return ResponseEntity.ok(jobPostResponseDtoList);
    // }
    
    // @GetMapping("/location")
    // public ResponseEntity<List<JobPostResponse>> getPostByLocationName(@RequestParam(value = "name", required = false) String name) {
    //     List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostByLocationName(name);
    //     return ResponseEntity.ok(jobPostResponseDtoList);
    // }
=======
	@Operation(summary = "Get a job post by ID", description = "Retrieve a job post by its ID",
		parameters = @Parameter(name = "id", description = "ID of the job post to be retrieved", required = true),
		responses = {
			@ApiResponse(
				responseCode = "200",
				description = "Successfully retrieved a job post, the data field of the response contains a JobPostResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				}),
			@ApiResponse(
				responseCode = "404",
				description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@GetMapping("/{id}")
	public ResponseEntity<ResponseTemplate<JobPostResponse>> getJobPostById(@PathVariable Long id) {
		ResponseTemplate<JobPostResponse> jobPostResponse = jobPostService.getJobPostById(id);
		if (jobPostResponse != null) {
			return ResponseEntity.ok(jobPostResponse);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/salary/range")
	public ResponseEntity<List<JobPostResponse>> getPostBySalaryRange(
		@RequestParam(value = "minSalary", required = false) Integer minSalary,
		@RequestParam(value = "max", required = false) Integer maxSalary) {
		List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostBySalaryRange(
			minSalary, maxSalary);
		return ResponseEntity.ok(jobPostResponseDtoList);
	}
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef

	@GetMapping("/location")
	public ResponseEntity<List<JobPostResponse>> getPostByLocationName(
		@RequestParam(value = "name", required = false) String name) {
		List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostByLocationName(name);
		return ResponseEntity.ok(jobPostResponseDtoList);
	}

	@GetMapping("/date")
	public ResponseEntity<List<JobPostResponse>> getPostByCreatedDate(
		@RequestParam(value = "created", required = false)
		String created) {
		List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostByCreatedDate(LocalDate.parse(created));
		return ResponseEntity.ok(jobPostResponseDtoList);
	}

	@Operation(
		summary = "Filter job posts",
		description = "Filter job posts based on salary range, location's name or created date"
	)
	@ApiResponse(
		responseCode = "200",
		description = "Filtered job posts returned",
		content = {
			@Content(
				mediaType = "application/json"
			)
		}
	)
	@GetMapping("/filter")
	public ResponseEntity<List<JobPostResponse>> filterPost(
		@RequestParam(value = "salary", required = false) Integer salary,
		@RequestParam(value = "minSalary", required = false) Integer minSalary,
		@RequestParam(value = "maxSalary", required = false) Integer maxSalary,
		@RequestParam(value = "location", required = false) String location,
		@RequestParam(value = "createdDate", required = false) String createdDate
	) {
		if (minSalary != null && maxSalary != null) {
			List<JobPostResponse> jobPostResponseList = jobPostService.getPostBySalaryRange(minSalary, maxSalary);
			return ResponseEntity.ok(jobPostResponseList);
		} else if (minSalary != null) {
			List<JobPostResponse> jobPostResponseList = jobPostService.getPostByMinSalary(minSalary);
			return ResponseEntity.ok(jobPostResponseList);
		} else if (maxSalary != null) {
			List<JobPostResponse> jobPostResponseList = jobPostService.getPostByMaxSalary(maxSalary);
			return ResponseEntity.ok(jobPostResponseList);
		} else if (location != null) {
			List<JobPostResponse> jobPostResponseList = jobPostService.getPostByLocationName(location);
			return ResponseEntity.ok(jobPostResponseList);
		} else if (createdDate != null) {
			List<JobPostResponse> jobPostResponseList = jobPostService.getPostByCreatedDate(
				LocalDate.parse(createdDate));
			return ResponseEntity.ok(jobPostResponseList);
		} else if (salary != null) {
			List<JobPostResponse> jobPostResponseList = jobPostService.postGetPostBySalary(salary);
			return ResponseEntity.ok(jobPostResponseList);
		}

<<<<<<< HEAD
        List<JobPostResponse> jobPostResponseDtoList = jobPostMapper.toJobPostToResponseList(jobPostList);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        return ResponseEntity.ok(jobPostResponseDtoList);
    }

    @PostMapping
<<<<<<< HEAD
    public ResponseEntity<JobPostResponseDto> createJobPost(
        @RequestBody JobPostRequestDto requestDto,
        @RequestParam List<Long> tagIds
    ) {
        JobPostResponseDto jobPostResponseDto = jobPostService.createJobPost(requestDto, tagIds);
=======
    public ResponseEntity<JobPostResponse> createJobPost(
        @RequestBody JobPostRequest request,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponse jobPostResponseDto = jobPostService.createJobPost(request, tagIds);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        return ResponseEntity.status(HttpStatus.CREATED).body(jobPostResponseDto);
    }

    @PutMapping("/{id}")
<<<<<<< HEAD
    public ResponseEntity<JobPostResponseDto> updateJobPost(
        @PathVariable Long id,
        @RequestBody JobPostRequestDto requestDto,
        @RequestParam List<Long> tagIds
    ) {
        JobPostResponseDto updatedJobPost = jobPostService.updateJobPost(id, requestDto, tagIds);
=======
    public ResponseEntity<JobPostResponse> updateJobPost(
        @PathVariable Long id,
        @RequestBody JobPostRequest requestDto,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponse updatedJobPost = jobPostService.updateJobPost(id, requestDto, tagIds);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        if (updatedJobPost != null) {
            return ResponseEntity.ok(updatedJobPost);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
=======
		return ResponseEntity.ok(new ArrayList<>());
	}

	@Operation(summary = "Search job posts", description = "Search job posts based on various criteria",
		parameters = {
			@Parameter(name = "keyword", description = "Keyword to search for in job title"),
			@Parameter(name = "location", description = "Location (City Name) to search for"),
			@Parameter(name = "employmentType", description = "Employment type to search for"),
			@Parameter(name = "salary", description = "Salary to search for"),
			@Parameter(name = "sortBy", description = "Field to sort by (createdDate, expectedSalary)"),
			@Parameter(name = "sortOrder", description = "Sort order (ASC or DESC), default is DESC"),
			@Parameter(name = "tags", description = "List of tags to search for")
		},
		responses = {
			@ApiResponse(responseCode = "200", description = "Successfully retrieved list of job posts, the data field of the response contains a list of JobPostResponse object", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseTemplate.class)),
			}),
			@ApiResponse(responseCode = "400", description = "Invalid request body", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)),
			})
		}
	)
	@GetMapping("/search")
	public ResponseEntity<PaginatedResponseTemplate<List<JobPostResponse>>> searchJobPosts(
		@RequestParam(required = false) @Size(
			max = 100,
			message = "Keyword must be less than 100 characters"
		)
		String keyword,
		@RequestParam(required = false) @Size(max = 100, message = "Location must be less than 100 characters"
		) String location,
		@RequestParam(required = false) @Size(max = 100) String employmentType,
		@RequestParam(required = false) @Positive @Max(1000000) Integer salary,
		@RequestParam(value = "sortBy", required = false)
		@Pattern(
			regexp = "createdDate|expectedSalary",
			message = "Sort by must be either createdDate or expectedSalary"
		)
		String sortBy,
		@RequestParam(value = "sortOrder", required = false)
		@Pattern(regexp = "asc|desc", message = "Sort order must be either asc or desc")
		String sortOrder,
		@RequestParam(value = "tags", required = false) List<String> tags,
		@RequestParam(defaultValue = "1") @Min(1) @Max(10000) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(50) int size
	) {
		PaginatedResponseTemplate<List<JobPostResponse>> response = jobPostService.searchJobPosts(
			keyword, location, employmentType, salary, sortBy, sortOrder, tags, page, size
		);
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Create a job post", description = "Create a new job post",
		responses = {
			@ApiResponse(responseCode = "201", description = "Successfully created a job post, the data field of the response contains JobPostResponse object",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class))),
			@ApiResponse(responseCode = "400", description = "Invalid request body",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
			@ApiResponse(responseCode = "409", description = "Job post with the same id already exists",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
			@ApiResponse(responseCode = "415", description = "Unsupported media type",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
			@ApiResponse(responseCode = "413", description = "Request payload too large",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
		}
	)
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ResponseTemplate<JobPostResponse>> createJobPost(
		@RequestPart(name = "data") @Valid JobPostRequest request,
		@RequestPart(value = "icon") MultipartFile iconImage
	) {
		if (iconImage == null) {
			throw new IllegalArgumentException("File cannot be empty");
		}
		ResponseTemplate<JobPostResponse> jobPostResponseDto = jobPostService.createJobPost(
			request,
			iconImage
		);
		return ResponseEntity.status(HttpStatus.CREATED).body(jobPostResponseDto);
	}
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef

	@Operation(summary = "Update a job post", description = "Update an existing job post by its ID",
		responses = {
			@ApiResponse(responseCode = "200", description = "Successfully updated a job post, the data field of the response contain a JobPostResponse object", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
			}),
			@ApiResponse(responseCode = "400", description = "Invalid request body", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)),
			}),
			@ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)),
			}),
			@ApiResponse(responseCode = "415", description = "Unsupported media type", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)),
			}),
			@ApiResponse(responseCode = "413", description = "Request payload too large", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)),
			})
		}
	)
	@PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ResponseTemplate<JobPostResponse>> updateJobPost(
		@PathVariable(name = "id") Long id,
		@RequestPart(name = "data") @Valid JobPostRequest request,
		@RequestPart(name = "icon", required = false) MultipartFile iconImage
	) {

		ResponseTemplate<JobPostResponse> updatedJobPost = jobPostService.updateJobPost(id,
			request, iconImage);

		return ResponseEntity.ok(updatedJobPost);
	}

	@Operation(summary = "Delete a job post", description = "Delete a job post by its ID",
		parameters = @Parameter(name = "id", description = "ID of the job post to be deleted", required = true),
		responses = {
			@ApiResponse(responseCode = "200", description = "Successfully deleted a job post", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
			}),
			@ApiResponse(responseCode = "400", description = "Invalid request body", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)),
			}),
			@ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)),
			})
		}
	)
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteJobPost(@PathVariable Long id) {
		boolean isDeleted = jobPostService.deleteJobPost(id);
		if (isDeleted) {
			String successMessage = "JobPost deleted successfully";
			return ResponseEntity.ok(successMessage);
		} else {
			String errorMessage = "JobPost could not be deleted with id: %s".formatted(id);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
		}
	}
}
