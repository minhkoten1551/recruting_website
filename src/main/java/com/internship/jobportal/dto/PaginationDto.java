package com.internship.jobportal.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.database.annotations.NotNull;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaginationDto {
//    @Min(1)
//    @Max(50)
//    @NotNull
    private int size;
//    @Min(1)
//    @Max(10000)
//    @NotNull
    private int page;
}
