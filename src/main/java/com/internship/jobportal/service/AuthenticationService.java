package com.internship.jobportal.service;


import com.internship.jobportal.dto.auth.AuthenticationRequest;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;


import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.WebRequest;

import java.io.IOException;
import java.util.Optional;


@Service
public interface AuthenticationService {
    AuthenticationResponse register(RegisterRequest request, boolean isInternal);
    AuthenticationResponse authenticate(AuthenticationRequest request);
    Optional<AuthenticationResponse> refreshToken(WebRequest request)
            throws IOException, BadCredentialsException, ExpiredJwtException;
}
