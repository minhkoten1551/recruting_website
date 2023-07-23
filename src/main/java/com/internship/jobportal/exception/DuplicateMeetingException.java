package com.internship.jobportal.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.CONFLICT)
public class DuplicateMeetingException extends RuntimeException {

    public DuplicateMeetingException(String message) {
        super(message);
    }
}

