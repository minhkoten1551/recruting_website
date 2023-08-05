package com.internship.jobportal.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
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
    private LocalDate meetingDate;
    @Schema(
            example = "12:00"
    )
    private LocalTime startHour;
    @Schema(
            example = "13:00"
    )
    private LocalTime endHour;
}
