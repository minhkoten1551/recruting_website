package com.intership.jobportal.controller;

import com.learning.springsecurity.greeting.auth.AuthenticationRequest;
import com.learning.springsecurity.greeting.auth.AuthenticationResponse;
import com.learning.springsecurity.greeting.auth.AuthenticationService;
import com.learning.springsecurity.greeting.auth.RegisterRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;

import java.io.IOException;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthenticationController {
    private final AuthenticationService service;
    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(
            @RequestBody RegisterRequest request
    ){
        return ResponseEntity.ok(service.register(request));
    }
    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(
            @RequestBody AuthenticationRequest request
    ){
        log.info(request.toString());
        return ResponseEntity.ok(service.authenticate(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthenticationResponse> refreshToken(WebRequest request
    ) throws IOException
    {
        var accessToken = service.refreshToken(request)
                .orElseThrow(); // TODO throw cannot get new token here
        return ResponseEntity.ok(accessToken);

    }
}
