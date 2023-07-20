package com.internship.jobportal.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class ResponseTemplate<T> {
    private Integer code;
    private String messages;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T data;
}
