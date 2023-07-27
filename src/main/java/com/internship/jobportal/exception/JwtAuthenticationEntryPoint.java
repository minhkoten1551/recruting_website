package com.internship.jobportal.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;
import java.time.LocalDateTime;
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException
    ) throws IOException, ServletException {
        String message;
        String errorCode;
        if (authException instanceof UsernameNotFoundException) {
            message = "Not registered account";
            errorCode = "NOT_REGISTERED_ACCOUNT";
        } else if (authException instanceof BadCredentialsException) {
            message = "Invalid username or password";
            errorCode = "INVALID_CREDENTIALS";
        } else if (authException instanceof LockedException) {
            message = "The account has been disabled";
            errorCode = "DISABLED_ACCOUNT";
        }
        else{
            message = authException.getMessage();
            errorCode = "FAILED_AUTHENTICATION";
        }
        ErrorDetail<String> errorDetail = new ErrorDetail<String>(
                LocalDateTime.now(),
                HttpStatus.UNAUTHORIZED,
                message,
                request.getRequestURI(),
                errorCode
        );
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        var objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.writeValue(response.getWriter(), errorDetail);
    }
}
