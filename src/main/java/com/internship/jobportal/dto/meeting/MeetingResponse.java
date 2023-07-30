package com.internship.jobportal.dto.meeting;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.ProfileEmail;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.contanst.InterviewType;
import com.internship.jobportal.model.contanst.MeetingStatus;
import io.swagger.v3.oas.annotations.media.Schema;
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
    @Schema(
          example = "11:00"
    )
    private LocalTime startHour;
    @Schema(
            example = "12:00"
    )
    private LocalTime endHour;
    private ProfileEmail interviewer;
    private ProfileEmail assignedBy;
    private ProfileEmail candidate;
    private Resume attachedCvId;
    private InterviewType type;
    private String meetingLink;
    private MeetingStatus status;

}

