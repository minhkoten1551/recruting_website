package com.internship.jobportal.dto.meeting;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class MeetingRequest{
    @NotBlank
    public String date;

    @NotBlank
    public String startHour;

    @NotBlank
    public String endHour;

    @NotBlank
    public String candidateName;

    @NotBlank
    public String position;

    @NotBlank
    public String interviewerName;

    @Pattern(regexp = "Scheduled|Completed|Canceled")
    public String status;
}


