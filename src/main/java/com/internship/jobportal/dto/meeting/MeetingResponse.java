package com.internship.jobportal.dto.meeting;

import com.internship.jobportal.dto.StatusDto;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MeetingResponse implements Serializable {

    private Long id;
    private OfficeLocationDto officeLocation;
    private String title;
    private LocalDate date;
    private String position;
    private LocalTime startHour;
    private LocalTime endHour;
    private AccountDto interviewer;
    private AccountDto assignedBy;
    private AccountDto candidate;
    private InterviewTypeDto type;
    private String meetingLink;
    private StatusDto status;

}

