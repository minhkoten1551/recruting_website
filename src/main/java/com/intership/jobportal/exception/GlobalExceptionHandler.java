package com.intership.jobportal.exception;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;


@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    /**
     * Handler for an existing account exception when registering for a new one
     *
     * Use-cases:
     * Existing email and Existing username
     * @author Le Thanh
     */
    @ExceptionHandler(ExistingException.class)
    public ResponseEntity<ErrorDetail<String>> handleExistingException(Exception exception, WebRequest request) {

        ErrorDetail<String> errorDetail = new ErrorDetail(
                LocalDateTime.now(),
                HttpStatus.UNAUTHORIZED,
                exception.getMessage(),
                request.getDescription(false),
                "INVALID_CREDENTIALS"
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(errorDetail);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorDetail<String>> handleExistingException(AuthenticationException ex, WebRequest request) {
        String message;
        String errorCode;
        if (ex instanceof UsernameNotFoundException) {
            message = "Not registered account";
            errorCode = "NOT_REGISTERED_ACCOUNT";
        } else if (ex instanceof BadCredentialsException) {
            message = "Invalid username or password";
            errorCode = "INVALID_CREDENTIALS";
        } else if (ex instanceof LockedException) {
            message = "The account has been disabled";
            errorCode = "DISABLED_ACCOUNT";
        }
        else{
            message = ex.getMessage();
            errorCode = "FAILED_AUTHENTICATION";
        }
        ErrorDetail<String> errorDetail = new ErrorDetail<String>(
                LocalDateTime.now(),
                HttpStatus.UNAUTHORIZED,
                message,
                request.getDescription(false),
                errorCode
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(errorDetail);
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ErrorDetail<String>> handleExistingException(JwtException ex, WebRequest request) {
        ErrorDetail<String> errorDetail = new ErrorDetail<String>(
                LocalDateTime.now(),
                HttpStatus.UNAUTHORIZED,
                ex.getMessage(),
                request.getDescription(false),
                "INVALID_JWT"
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(errorDetail);
    }
    @ExceptionHandler(MeetingNotFoundException.class)
    public ResponseEntity<ErrorDetail<String>> handleMeetingFoundException(MeetingNotFoundException ex, WebRequest request) {
        ErrorDetail<String> errorDetail = new ErrorDetail<>(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getDescription(false),
                    "RESOURCE_NOT_FOUND_IN_GET_MEETING"
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(errorDetail);
    }


    @ExceptionHandler(DuplicateMeetingException.class)
    public ResponseEntity<ErrorDetail<String>> handleDuplicateMeetingException(DuplicateMeetingException ex, WebRequest request) {
        ErrorDetail<String> errorDetail = new ErrorDetail<>(
                LocalDateTime.now(),
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request.getDescription(false),
                "DUPLICATE_RESOURCE_IN_ADD_MEETING"
        );
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(errorDetail);
    }

    /**
     * Exception Handler for those thrown by validation exceptions
     *
     * @author Le Thanh
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            @NotNull MethodArgumentNotValidException ex,
            @NotNull HttpHeaders headers,
            @NotNull HttpStatusCode status,
            WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        List<ObjectError> errorList = ex.getBindingResult().getAllErrors();
        errorList.forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName, message);
        });
        ErrorDetail<Map<String, String>> errorDetailsList = new ErrorDetail<>(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST,
                errors,
                request.getDescription(false),
                "INVALID_REGISTRATION_FORM"
        );
        return ResponseEntity.badRequest()
                .body(errorDetailsList);
    }
}
