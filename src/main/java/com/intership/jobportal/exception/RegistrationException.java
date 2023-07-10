package com.intership.jobportal.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
@Getter
public abstract class RegistrationException extends RuntimeException {
    protected String field;
    protected String value;
    public RegistrationException(String field, String value, String message) {
        super(message);
        this.field = field;
        this.value = value;
    }
}
