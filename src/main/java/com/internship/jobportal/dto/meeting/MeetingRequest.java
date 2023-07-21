package com.internship.jobportal.dto.meeting;

import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.model.meeting.Status;
import com.internship.jobportal.model.post.OfficeLocation;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class MeetingRequest implements Serializable {
    private OfficeLocationDto officeLocation;
    private String title;
    private LocalDate date;
    private String description;
    private LocalTime startHour;
    private LocalTime endHour;
    private AccountDto interviewer;
    private AccountDto assignedBy;
    private AccountDto candidate;
    private InterviewTypeDto type;
    private String meetingLink;
    private StatusDto status;
}
