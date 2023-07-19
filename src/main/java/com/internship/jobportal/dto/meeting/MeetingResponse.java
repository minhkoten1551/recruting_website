package com.internship.jobportal.dto.meeting;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MeetingResponse{

    public long id;
    public String date;
    public String startHour;
    public String endHour;
    public String candidateName;
    public String position;
    public String interviewerName;
    public String status;

}

