package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.AuthenticationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
}
