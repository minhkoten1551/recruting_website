package com.internship.jobportal.service;


import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.auth.AuthenticationRequest;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;


import com.internship.jobportal.exception.ExistingException;
import com.internship.jobportal.exception.InvalidRoleException;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.context.request.WebRequest;

import java.util.Optional;

public interface AuthenticationService {
    /**
     * Register for a new account
     *
     * @param request    information of account to be created
     * @param isInternal false once register is invoked for a standard (external) account. Otherwise, true
     * @return AuthenticationResponse access token and refresh token for the new account
     * @throws ExistingException    if username or email is not already registered
     * @throws InvalidRoleException the assigned role is an external role while isInternal=true
     * @author Le Thanh
     */
    ResponseTemplate<AuthenticationResponse> register(RegisterRequest request, boolean isInternal);
    ResponseTemplate<AuthenticationResponse> authenticate(AuthenticationRequest request);

    /**
     * Return a new token for user with the valid refresh token
     *
     * @throws BadCredentialsException thrown by isTokenValid()
     * @throws ExpiredJwtException     thrown by isTokenValid()
     */
    Optional<AuthenticationResponse> refreshToken(WebRequest request)
            throws Exception;

    boolean verify(String username);
}
