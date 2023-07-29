package com.internship.jobportal.exception;

import io.jsonwebtoken.JwtException;
<<<<<<< HEAD
=======
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import java.util.ArrayList;
import org.apache.tomcat.util.http.fileupload.impl.FileSizeLimitExceededException;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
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
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@ControllerAdvice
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
                HttpStatus.CONFLICT,
                exception.getMessage(),
                request.getDescription(false),
                "INVALID_CREDENTIALS"
        );
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(errorDetail);
    }

    @ExceptionHandler({AuthenticationException.class, AccessDeniedException.class})
    public ResponseEntity<ErrorDetail<String>> handleSpringSecurityException(Exception ex, WebRequest request) {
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
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseEntity<ErrorDetail<String>> handleJWTException(JwtException ex, WebRequest request) {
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
                "INVALID_PARAMETER"
        );
        return ResponseEntity.badRequest()
                .body(errorDetailsList);
    }
<<<<<<< HEAD
=======

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorDetail> handleDuplicateResourceException(
        DuplicateResourceException exception,
        WebRequest request
    ) {
        ErrorDetail errorDetail = new ErrorDetail(
            LocalDateTime.now(),
            HttpStatus.CONFLICT,
            exception.getMessage(),
            request.getDescription(false),
            String.valueOf(HttpStatus.CONFLICT.value())
        );
        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(errorDetail);
    }

    @ExceptionHandler(ClassCastException.class)
    public ResponseEntity<ErrorDetail> handleConversionException(
        ClassCastException exception,
        WebRequest request
    ) {
        ErrorDetail errorDetail = new ErrorDetail(
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST,
            exception.getMessage(),
            request.getDescription(false),
            String.valueOf(HttpStatus.BAD_REQUEST.value())
        );
        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(errorDetail);
    }

    @ExceptionHandler({ResourceNotFoundException.class, InvalidRoleException.class})
    public ResponseEntity<ErrorDetail> handleResourceNotFoundException(
        Exception exception,
        WebRequest request
    ) {
        ErrorDetail errorDetail = new ErrorDetail(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND,
            exception.getMessage(),
            request.getDescription(false),
            String.valueOf(HttpStatus.NOT_FOUND.value())
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(errorDetail);
    }



    @ExceptionHandler(FileSizeLimitExceededException.class)
    public ResponseEntity<ErrorDetail> handleFileSizeLimitExceeded(
        FileSizeLimitExceededException exception,
        WebRequest request
    ) {
        ErrorDetail errorDetail = new ErrorDetail(
            LocalDateTime.now(),
            HttpStatus.PAYLOAD_TOO_LARGE,
            exception.getMessage(),
            request.getDescription(false),
            String.valueOf(HttpStatus.PAYLOAD_TOO_LARGE.value())
        );
        return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE)
            .body(errorDetail);
    }

    @ExceptionHandler(FileFormatException.class)
    public ResponseEntity<ErrorDetail> handleFileFormatException(
        FileFormatException exception,
        HttpServletRequest request
    ) {
        ErrorDetail errorDetail = new ErrorDetail(
            LocalDateTime.now(),
            HttpStatus.UNSUPPORTED_MEDIA_TYPE,
            exception.getMessage(),
            request.getRequestURI(),
            String.valueOf(HttpStatus.UNSUPPORTED_MEDIA_TYPE.value())
        );
        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
            .body(errorDetail);
    }

<<<<<<< HEAD
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<ErrorDetail> handleServiceException(
        ServiceException exception,
        HttpServletRequest request
    ) {
        ErrorDetail errorDetail = new ErrorDetail(
            LocalDateTime.now(),
            HttpStatus.INTERNAL_SERVER_ERROR,
            exception.getMessage(),
            request.getRequestURI(),
            String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value())
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(errorDetail);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorDetail> handleIllegalArgumentException(
    		IllegalArgumentException exception,
    		HttpServletRequest request
    ) {
    	ErrorDetail errorDetail = new ErrorDetail(
    			LocalDateTime.now(),
    			HttpStatus.BAD_REQUEST,
    			exception.getMessage(),
    			request.getRequestURI(),
    			String.valueOf(HttpStatus.BAD_REQUEST.value())
    	);
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST)
    			.body(errorDetail);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorDetail> handleConstraintViolationException(
    		ConstraintViolationException exception,
    		HttpServletRequest request
    ) {
        List<String> errors = new ArrayList<>();
        exception.getConstraintViolations().forEach((error) -> {
            errors.add(error.getMessage());
        });
    	ErrorDetail errorDetail = new ErrorDetail(
    			LocalDateTime.now(),
    			HttpStatus.BAD_REQUEST,
                errors,
    			request.getRequestURI(),
    			String.valueOf(HttpStatus.BAD_REQUEST.value())
    	);
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST)
    			.body(errorDetail);
    }
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
}
