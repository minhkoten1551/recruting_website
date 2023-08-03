package com.internship.jobportal.dto.meeting;


import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFilter;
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
public class MeetingRequest implements Serializable {
    private Long officeLocationId;
    private String title;
    @Schema(
            example = "2023-12-01"
    )
    private LocalDate date;
    @Schema(
            example = "Front-end"
    )
    private String position;
    @Schema(
            example = "11:00"
    )
    private LocalTime startHour;
    @Schema(
            example = "12:00"
    )
    private LocalTime endHour;
    private Long interviewerId;
    private Long assignedById;
    private Long candidateId;
    private Long attachedCvId;
    private InterviewType type;
    private String meetingLink;
    private MeetingStatus status;
    private Long applicationId;

}


