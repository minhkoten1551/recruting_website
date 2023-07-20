package com.internship.jobportal.dto.meeting;

import com.internship.jobportal.validator.ValidEnum;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class MeetingRequest{
    @NotNull
    @Future
    public LocalDate date;

    @NotNull
    public LocalTime startHour;

    @NotNull
    public LocalTime endHour;

    @NotBlank
    public String candidateName;

    @NotBlank
    public String position;

    @NotBlank
    public String interviewerName;

    @Pattern(regexp = "Scheduled|Completed|Canceled")
    public String status;

}


