package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.utils.DtoUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
    @PatchMapping
    public ResponseEntity<ResponseTemplate<ProfileDto>> editProfile(
            @Valid @RequestPart(value = "data") ProfileDto profileDto,
            @RequestPart(required = false, value = "avatar") MultipartFile avatarImage,
            Principal principal
    ) {
        var savedProfile = accountService.editProfile(principal.getName(), DtoUtil.filterNullValue(profileDto), avatarImage);
        var result = ResponseTemplate.<ProfileDto>builder()
                .code(HttpStatus.OK.value())
                .data(savedProfile)
                .messages("Updated Successfully")
                .build();
        return ResponseEntity.ok(result);
    }
}
