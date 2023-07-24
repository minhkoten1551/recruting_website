package com.internship.jobportal.exception;

import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorDetail<T> {
    private LocalDateTime timestamp;
    private HttpStatus status;
    private T errors;
    private String path;
    private String errorCode;
}
