package com.internship.jobportal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.validator.constraints.Range;

import javax.annotation.Nullable;

@Getter
@Setter
@NoArgsConstructor
public class PaginationDto {
    @Range(min = 1, max = 50, message = "size must be in range [1,50]")
    @JsonProperty(defaultValue = "10")
    @Nullable
    private Integer size;
    @Range(min = 1, max = 10000, message = "page must be in range [1,10000]")
    @JsonProperty(defaultValue = "1")
    @Nullable
    private Integer page;
}
