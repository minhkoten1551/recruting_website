package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.AuthenticationService;
import com.internship.jobportal.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/accounts")
@Tag(
        name = "Account API",
        description = "Admin can use this endpoints to carry out any CRUD operations involving accounts in the system."
)
@RequiredArgsConstructor
public class AccountController {
    private final AuthenticationService authService;
    private final AccountService accountService;
    @PostMapping(value = "/create")
    public ResponseEntity<ResponseTemplate<AuthenticationResponse>> createInternalAcc(
            @Valid @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.register(request, true));
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAccounts() {
        return ResponseEntity.ok(accountService.getAccounts());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseTemplate<ProfileDto>> editProfile(
            @PathVariable("id") Long id,
            @RequestBody Map<Object, Object> fields
            ) {
        var savedProfile = accountService.editProfile(id, fields);
        var result = ResponseTemplate.<ProfileDto>builder()
                .code(HttpStatus.OK.value())
                .data(savedProfile)
                .messages("Updated Successfully")
                .build();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseTemplate<UserDto>> findAccount(@PathVariable("id") Long id) {
        UserDto savedUser = accountService.getAccount(id);
        var result = ResponseTemplate.<UserDto>builder()
                .data(savedUser)
                .messages("Retrieved Successfully")
                .code(HttpStatus.OK.value())
                .build();
        return ResponseEntity.ok(result);
    }
}
