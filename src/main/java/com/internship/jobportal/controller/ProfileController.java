package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.utils.DtoUtil;
import com.internship.jobportal.service.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.security.Principal;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
public class ProfileController {

	private final ProfileService profileService;
	private final AccountService accountService;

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

	@PatchMapping
	public ResponseEntity<ResponseTemplate<ProfileDto>> editProfile(
		@Valid @RequestPart(value = "data") ProfileDto profileDto,
		@RequestPart(required = false, value = "avatar") MultipartFile avatarImage,
		Principal principal
	) {
		var savedProfile = accountService.editProfile(principal.getName(),
			DtoUtil.filterNullValue(profileDto), avatarImage);
		var result = ResponseTemplate.<ProfileDto>builder()
			.code(HttpStatus.OK.value())
			.data(savedProfile)
			.messages("Updated Successfully")
			.build();
		return ResponseEntity.ok(result);
	}
    @GetMapping("/{username}")
    public ResponseEntity<ResponseTemplate<ProfileDto>> getProfileByUsername(@PathVariable String username) {
        ProfileDto profileDto = accountService.getProfileByUsername(username);
        if (profileDto == null) {
            return ResponseEntity.notFound().build();
        }
        var result = ResponseTemplate.<ProfileDto>builder()
                .code(HttpStatus.OK.value())
                .data(profileDto)
                .messages("Profile retrieved successfully")
                .build();
        return ResponseEntity.ok(result);
    }
}
