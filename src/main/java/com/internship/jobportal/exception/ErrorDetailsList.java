package com.internship.jobportal.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * {@code ErrorDetails} is the common POJO for an exception returned to the client
 *
 * @author Le Thanh
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorDetailsList {
    private LocalDateTime timestamp;
    private HttpStatus status;
    private Map<String, String> message;
    private String path;
    private String errorCode;
}
