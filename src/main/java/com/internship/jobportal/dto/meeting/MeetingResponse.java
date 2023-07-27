package com.internship.jobportal.dto.meeting;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import com.internship.jobportal.model.contanst.InterviewType;
import com.internship.jobportal.model.contanst.MeetingStatus;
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
    private ProfileDto interviewer;
    private ProfileDto assignedBy;
    private ProfileDto candidate;
    private InterviewType type;
    private String meetingLink;
    private MeetingStatus status;

}

