package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.utils.DtoUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PatchMapping;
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
}
