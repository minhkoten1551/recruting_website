package com.internship.jobportal.dto.template;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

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
