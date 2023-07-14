package com.internship.jobportal.controller;

import com.internship.jobportal.dto.auth.AuthenticationRequest;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;

import java.io.IOException;

@Tag(
        name = "Authentication API",
        description = "API serves authentication-related functionalities: authenticate user, get refresh token, register new account (only for candidate account)"
)
@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthenticationController {
    private final AuthenticationService service;
    @Operation(
            summary = "Login endpoint",
            description = "Request to this endpoint for login"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully Login"
    )
    @PostMapping
    public ResponseEntity<AuthenticationResponse> authenticate(
            @Valid @RequestBody AuthenticationRequest request
    ) {
        return ResponseEntity.ok(service.authenticate(request));
    }
    @Operation(
            summary = "Register for a new account",
            description = "Use this endpoint to register a Candidate account"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP status code 201 CREATED"
    )
    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.register(request, false));
    }

    @Operation(
            summary = "Refresh endpoint",
            description = "Once the given access token expired, " +
                    "this endpoint provides way to request for a new access token " +
                    "as long as the given refresh token is valid"
    )
    @ApiResponse(
            responseCode = "200",
            description = "New access token created"
    )
    @PostMapping("/refresh")
    public ResponseEntity<AuthenticationResponse> refreshToken(
            WebRequest request
    ) throws IOException {
        var accessToken = service.refreshToken(request).orElseThrow(
                () -> new BadCredentialsException("Token is invalid")
        );
        return ResponseEntity.ok(accessToken);
    }
}
