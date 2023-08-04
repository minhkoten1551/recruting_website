package com.internship.jobportal.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom Exception for Registration exceptions
 *
 * Custom version for exceptions thrown by registration with an existing email
 * or an existing username
 * @author Le Thanh
 */
@Getter
@ResponseStatus(HttpStatus.CONFLICT)
public class ExistingException extends  RuntimeException {
    private final String field;
    private final String value;
    public ExistingException(String field, String value){
        super(String.format("%s: %s already exists", field, value));
        this.field = field;
        this.value = value;
    }
    public ExistingException(String msg) {
        super(msg);
        field = null;
        value = null;
    }
}
