package com.internship.jobportal.exception;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class InvalidTokenException extends AuthenticationException {
    private String token;

    public InvalidTokenException(String token) {
        super(String.format("TOKEN_EXCEPTION: %s is not a valid token", token));
        this.token = token;
    }
}
