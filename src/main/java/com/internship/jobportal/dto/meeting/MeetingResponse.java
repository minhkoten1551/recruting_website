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
    public String title;
    public String assignedFullName;
    public String candidateName;
    public Date time;
    public String description;
    public String status;

}

