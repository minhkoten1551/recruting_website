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
    public String title;

    @NotNull
    public Date time;

    @NotBlank
    public String description;

    @Pattern(regexp = "Available|Taken")
    public String status;
}


