package com.internship.jobportal.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import javax.annotation.Nullable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaginationDto {
    @Min(1)
    @Max(50)
    @NotNull
    private int size;
    @Min(1)
    @Max(10000)
    private int page;
}
