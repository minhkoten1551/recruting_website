package com.internship.jobportal.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MeetingTime {
    @JsonFormat(pattern = "dd-MM-yyyy")
    @Schema(
        example = "03-12-2023"
    )
    @Future
    private LocalDate date;
    @Schema(
            example = "12:00"
    )
    @JsonFormat(pattern = "HH:mm")
    private LocalTime startHour;
    @Schema(
            example = "13:00"
    )
    @JsonFormat(pattern = "HH:mm")
    private LocalTime endHour;
}
