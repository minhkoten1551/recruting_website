package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.service.OfficeLocationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/office-locations")
@RequiredArgsConstructor
public class OfficeLocationController {

	private final OfficeLocationService officeLocationService;

	@Operation(summary = "Get office locations", description = "Get office locations",
		parameters = {
			@Parameter(name = "keyword", description = "Keyword to search office locations by", required = false),
			@Parameter(name = "page", description = "Page number to get office locations", required = false),
			@Parameter(name = "size", description = "Number of office locations per page", required = false)
		},
		responses = {
			@ApiResponse(
				responseCode = "200",
				description = "Successfully retrieved office locations, the data field of the response contains a PaginatedResponseTemplate object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseTemplate.class)),
				}),
			@ApiResponse(
				responseCode = "404",
				description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@GetMapping()
	public ResponseEntity<PaginatedResponseTemplate<List<OfficeLocationDto>>> getOfficeLocations(
		@RequestParam(value = "keyword", required = false)
		@Size(max = 50, message = "Keyword must be less than or equal to 50 characters")
		String keyword,
		// pagination
		@RequestParam(value = "page", defaultValue = "1")
		@Range(min = 1, max = 10000)
		int page,
		@RequestParam(value = "size", defaultValue = "10")
		@Range(min = 1, max = 50)
		int size
	) {
		PaginatedResponseTemplate<List<OfficeLocationDto>> response = officeLocationService.getOfficeLocationsByKeyword(
			keyword, page, size);
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Get office location info by ID", description = "Retrieve a office location by its ID",
		parameters = @Parameter(name = "id", description = "ID of the office location to be retrieved", required = true),
		responses = {
			@ApiResponse(
				responseCode = "200",
				description = "Successfully retrieved a office location, the data field of the response contains a OfficeLocationResponse object",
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
	public ResponseEntity<ResponseTemplate<OfficeLocationDto>> getOfficeLocationById(
		@PathVariable Long id) {
		ResponseTemplate<OfficeLocationDto> response = officeLocationService.getOfficeLocationById(id);
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Create a new office location", description = "Create a new office location",
		responses = {
			@ApiResponse(
				responseCode = "200",
				description = "Successfully created a new office location, the data field of the response contains a OfficeLocationResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				})
		}
	)
	@PostMapping
	public ResponseEntity<ResponseTemplate<OfficeLocationDto>> createOfficeLocation(
		@RequestBody @Valid OfficeLocationDto officeLocationDto){
		ResponseTemplate<OfficeLocationDto> response = officeLocationService.createOfficeLocation(officeLocationDto);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(response);
	}

	@Operation(summary = "Update a office location", description = "Update a office location",
		parameters = @Parameter(name = "id", description = "ID of the office location to be updated", required = true),
		responses = {
			@ApiResponse(
				responseCode = "200",
				description = "Successfully updated a office location, the data field of the response contains a OfficeLocationResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				}),
			@ApiResponse(
				responseCode = "404",
				description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@PutMapping("/{id}")
	public ResponseEntity<ResponseTemplate<OfficeLocationDto>> updateOfficeLocation(
		@PathVariable Long id,
		@RequestBody @Valid OfficeLocationDto officeLocationDto) {
		ResponseTemplate<OfficeLocationDto> response = officeLocationService.updateOfficeLocation(id, officeLocationDto);
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Delete a office location", description = "Delete a office location",
		parameters = @Parameter(name = "id", description = "ID of the office location to be deleted", required = true),
		responses = {
			@ApiResponse(
				responseCode = "200",
				description = "Successfully deleted a office location, the data field of the response contains a OfficeLocationResponse object",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseTemplate.class)),
				}),
			@ApiResponse(
				responseCode = "404",
				description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseTemplate<OfficeLocationDto>> deleteOfficeLocation(
		@PathVariable Long id) {
		ResponseTemplate<OfficeLocationDto> response = officeLocationService.deleteOfficeLocation(id);
		return ResponseEntity.ok(response);
	}
}
