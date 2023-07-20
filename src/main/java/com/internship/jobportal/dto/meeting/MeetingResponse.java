package com.internship.jobportal.dto.meeting;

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
public class MeetingResponse{

    public long id;
    public LocalDate date;
    public LocalTime startHour;
    public LocalTime endHour;
    public String candidateName;
    public String position;
    public String interviewerName;
    public String status;

}

