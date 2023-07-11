package com.intership.jobportal.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import javax.naming.AuthenticationException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Handler for an existing account exception when registering for a new one
     * <p>
     * Use-cases: Existing email and Existing username
     *
     * @author Le Thanh
     */
    @ExceptionHandler({ExistingException.class, AuthenticationException.class})
    public ResponseEntity<ErrorDetail> handleExistingException(Exception exception,
        WebRequest request) {
        ErrorDetail errorDetail = new ErrorDetail(
            LocalDateTime.now(),
            HttpStatus.UNAUTHORIZED,
            exception.getMessage(),
            request.getDescription(false),
            "INVALID_CREDENTIALS"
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
        MethodArgumentNotValidException ex,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        List<ObjectError> errorList = ex.getBindingResult().getAllErrors();
        errorList.forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName, message);
        });
        ErrorDetailsList errorDetailsList = new ErrorDetailsList(
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST,
            errors,
            request.getDescription(false),
            "INVALID_REGISTRATION_FORM"
        );
        return ResponseEntity.badRequest()
            .body(errorDetailsList);
    }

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

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorDetail> handleResourceNotFoundException(
        ResourceNotFoundException exception,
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

}
