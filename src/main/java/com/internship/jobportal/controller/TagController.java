package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.exception.IllegalArgumentException;
import com.internship.jobportal.service.TagService;
import com.internship.jobportal.dto.TagDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
@Tags(
	value = @Tag(
		name = "Tag Controller",
		description = "API serves for doing CRUD operations with tags"
	)
)
@ApiResponses(value = {
	@ApiResponse(responseCode = "401", description = "You are not authorized to view the resource",
		content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
	@ApiResponse(responseCode = "403", description = "Accessing the resource you were trying to reach is forbidden",
		content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class))),
})
@Validated
public class TagController {

	private final TagService tagService;

//	@Operation(summary = "Get all tags", description = "Retrieve all tags, the data field of the response contains a list of TagDto objects",
//		responses = {
//			@ApiResponse(responseCode = "200", description = "Tags retrieved",
//				content = @Content(mediaType = "application/json", schema = @Schema(implementation = TagDto.class))),
//		}
//	)
//	@GetMapping
//	public ResponseEntity<PaginatedResponseTemplate<List<TagDto>>> getTags(
//		@RequestParam(defaultValue = "1") @Min(1) int page,
//		@RequestParam(defaultValue = "10") @Min(1) @Max(50) int size
//	) {
//		PaginatedResponseTemplate<List<TagDto>> response = tagService.getTags(page, size);
//		return ResponseEntity.ok(response);
//	}

	@Operation(summary = "Get tag by ID", description = "Retrieve a tag by its ID, the data field of the response contains TagDto object",
		parameters = @Parameter(name = "id", description = "ID of the tag to be retrieved", required = true),
		responses = {
			@ApiResponse(responseCode = "200", description = "Tag retrieved",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = TagDto.class))),
			@ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@GetMapping("/{id}")
	public ResponseEntity<ResponseTemplate<TagDto>> getTagById(@PathVariable Long id) {
		ResponseTemplate<TagDto> response = tagService.getTagById(id);
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Search tags by name", description = "Search tags by name, the data field of the response contains a list of TagDto objects",
		parameters = {
			@Parameter(name = "keyword", description = "Keyword to search tags by", required = true),
			@Parameter(name = "page", description = "Page number to get tags", required = false),
			@Parameter(name = "size", description = "Number of tags per page", required = false)
		},
		responses = {
			@ApiResponse(responseCode = "200", description = "Tags retrieved",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = TagDto.class))),
			@ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@GetMapping()
	public ResponseEntity<PaginatedResponseTemplate<List<TagDto>>> searchTags(
		@RequestParam(defaultValue = "1") @Min(1) @Max(10000) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(50) int size,
		@RequestParam @Size(max = 50, message = "Keyword must be less than 50 characters")
		String keyword
	) {
		PaginatedResponseTemplate<List<TagDto>> response = tagService.getTagsByName(keyword, page,
			size);
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Create tag", description = "Create a tag, the data field of the response contains TagDto object",
		responses = {
			@ApiResponse(responseCode = "201", description = "Tag created",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = TagDto.class))),
			@ApiResponse(responseCode = "400", description = "Invalid request",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@PostMapping
	public ResponseEntity<TagDto> createTag(@RequestBody @Valid TagDto tag) {
		TagDto createdTag = tagService.createTag(tag);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdTag);
	}

	@Operation(summary = "Update tag", description = "Update a tag by its ID, the data field of the response contains TagDto object",
		parameters = @Parameter(name = "id", description = "ID of the tag to be updated", required = true),
		responses = {
			@ApiResponse(responseCode = "200", description = "Tag updated",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = TagDto.class))),
			@ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@PutMapping("/{id}")
	public ResponseEntity<TagDto> updateTag(@PathVariable Long id, @RequestBody @Valid TagDto tag) {
		TagDto updatedTag = tagService.updateTag(id, tag);
		return ResponseEntity.ok(updatedTag);
	}

	@Operation(summary = "Delete tag", description = "Delete a tag by its ID, the data field of the response contains TagDto object",
		parameters = @Parameter(name = "id", description = "ID of the tag to be deleted", required = true),
		responses = {
			@ApiResponse(responseCode = "200", description = "Tag deleted",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = TagDto.class))),
			@ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseTemplate<TagDto> > deleteTag(@PathVariable Long id) {
		ResponseTemplate<TagDto> response = tagService.deleteTag(id);
		return ResponseEntity.ok(response);
	}
}
