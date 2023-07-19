package com.internship.jobportal.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorDetail<T> {
    private LocalDateTime timestamp;
    private HttpStatus status;
    private T message;
    private String path;
    private String errorCode;
}
