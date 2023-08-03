package com.internship.jobportal.controller;

import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.ProfileService;
import com.internship.jobportal.utils.DtoUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
public class ProfileController {
	private final ProfileService profileService;
	private final AccountService accountService;
	private final DtoUtil dtoUtil;
	@Operation(summary = "Edit user profile",
			description = "API used to update profile of a specific user who made this request",
			responses = {
			@ApiResponse(responseCode = "200", description = "Update successfully", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ProfileDto.class))
			}),
			@ApiResponse(responseCode = "404", description = """
					1. Invalid first name or last name (contains digits or special characters)
					2. Phone number format violates standard form of Vietnamese phone number
					3. Unknown gender value (only accepts **MALE** or **FEMALE**)
					**Notes**: MALE and FEMALE are case sensitive
					""",
					content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
	})
	@PatchMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ResponseTemplate<ProfileDto>> editProfile(
		@Valid @RequestPart(value = "data") ProfileDto profileDto,
		@RequestPart(required = false, value = "avatar") MultipartFile avatarImage,
		Principal principal
	) {
		var savedProfile = accountService.editProfile(principal.getName(),
			dtoUtil.filterNullValue(profileDto), avatarImage);
		var result = ResponseTemplate.<ProfileDto>builder()
			.code(HttpStatus.OK.value())
			.data(savedProfile)
			.messages("Updated Successfully")
			.build();
		return ResponseEntity.ok(result);
	}

	@Operation(
		summary = "Create new profile",
		description = "Use this endpoint to create a new profile"
	)
	@ApiResponse(
		responseCode = "201",
		description = "Successfully created"
	)
	@PostMapping
	public ResponseEntity<ResponseTemplate<ProfileDto>> createProfile(@Valid @RequestBody ProfileDto profileDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
			.body(profileService.createProfile(profileDto));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseTemplate> getProfile(@PathVariable long id) {
		return ResponseEntity.ok(profileService.getProfileById(id));
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseTemplate<ProfileDto>> updateProfile(
		@PathVariable Long id, @RequestBody ProfileDto profileDto) {
		ResponseTemplate<ProfileDto> profile = profileService.updateProfile(id, profileDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(profile);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProfile(@PathVariable Long id) {
		boolean isDeleted = profileService.deleteProfile(id);
		if (!isDeleted) {
			String errorMessage = "Profile could not be deleted with id: %s".formatted(id);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
		} else {
			String successMessage = "Profile is deleted successfully!";
			return ResponseEntity.ok(successMessage);
		}
	}

	@GetMapping
	public ResponseEntity<List<ProfileDto>> getAllProfile() {
		return ResponseEntity.ok(profileService.getAllProfiles());
	}
}
