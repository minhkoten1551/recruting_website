package com.internship.jobportal.controller;

import com.internship.jobportal.service.AuthenticationService;
import com.internship.jobportal.dto.auth.AuthenticationRequest;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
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
<<<<<<< HEAD
    name = "Authentication enpoints",
=======
    name = "Authentication APIs",
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
    description = "REST API for login/logout/register services"
)
@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
@Slf4j
//@Profile("production")
public class AuthenticationController {
    private final AuthenticationService service;

    @Operation(
            summary = "Register for a new account",
            description = "This endpoint is used for creating a new account"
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
                .body(service.register(request));
    }
    @Operation(
            summary = "Login endpoint",
            description = "Request to this endpoint for login"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully Login"
    )
    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> authenticate(
            @Valid @RequestBody AuthenticationRequest request
    ) {
        return ResponseEntity.ok(service.authenticate(request));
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
    public ResponseEntity<AuthenticationResponse> refreshToken(WebRequest request
    ) throws IOException {
        var accessToken = service.refreshToken(request).orElseThrow(
                () -> new BadCredentialsException("Token is invalid")
        );
        return ResponseEntity.ok(accessToken);
    }
}
