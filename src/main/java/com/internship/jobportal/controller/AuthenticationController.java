package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.auth.AuthenticationRequest;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.service.AuthenticationService;
import io.jsonwebtoken.security.SignatureException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.ServletException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.context.request.WebRequest;


@Tag(
        name = "Authentication API",
        description = "API serves authentication-related functionalities: authenticate user, get refresh token, register new account (only for candidate account)"
)
@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService service;

    @Operation(
            summary = "Login endpoint",
            description = "Request to this endpoint for login"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully Login",
                    content = {
                        @Content(
                                mediaType = "application/json",
                                schema = @Schema(implementation = AuthenticationResponse.class))
            }),
            @ApiResponse(
                    responseCode = "403",
                    description = "Login failed",
                    content = {
                            @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorDetail.class))
                    })})
    @PostMapping(value = "/login")
    public ResponseEntity<ResponseTemplate<AuthenticationResponse>> authenticate(
            @Valid @RequestBody AuthenticationRequest request
    ) {
        return ResponseEntity.ok(service.authenticate(request));
    }

    @Operation(
            summary = "Register for a new account",
            description = "Use this endpoint to register a Candidate account"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Successfully Registered",
                    content = {
                            @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseTemplate.class))
                    }),
            @ApiResponse(
                    responseCode = "400",
                    description = """
                    - Gender is not MALE or FEMALEUsername is less than 2 characters and contains whitespace
                    - Firstname is less than 2 characters or greater than 15 characters long
                    - Lastname is less than 2 characters or greater than 15 characters long
                    - Password is shorter than 8 characters and contains one capital letter, and one digit
                    - Email is not valid form ( e.g: lack of @ )
                    - Phone number is not a valid Vietnamese phone number
                    - Lack of required fields: username, password, email, firstname, lastname
                    - Entered roles are not valid
                    """,
                    content = {
                            @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorDetail.class))
                    }),
                    @ApiResponse(
                            responseCode = "409",
                            description = """
                            - Email already exists
                            - Username already exists
                            """,
                            content = {
                                    @Content(
                                            mediaType = "application/json",
                                            schema = @Schema(implementation = ErrorDetail.class))
                            })
                    }
            )

    @PostMapping(value = "/register")
    public ResponseEntity<ResponseTemplate<AuthenticationResponse>> register(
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
            description = "New access token created",
            content = {
            @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AuthenticationResponse.class))}
    )
    @GetMapping(value = "/refresh")
    public ResponseEntity<AuthenticationResponse> refreshToken(
            WebRequest request,
            @Parameter(description = "JWT token", required = true)
            @RequestHeader(HttpHeaders.AUTHORIZATION)
                String authHeader
    ) throws Exception {
        if (authHeader == null) {
            throw new ServletException("Required request header 'Authorization' is missing");
        }
        AuthenticationResponse authResponse = service.refreshToken(request)
                .orElseThrow(() -> new SignatureException("Invalid refresh token"));
        return ResponseEntity.ok(authResponse);
    }

    @GetMapping("/verify")
    public String verify(@Param("username") String username){
        if (service.verify(username)){
            return "success";
        } else {
            return "fail";
        }
    }

}
