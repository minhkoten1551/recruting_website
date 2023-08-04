package com.internship.jobportal.dto.meeting;


import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import com.internship.jobportal.model.contanst.InterviewType;
import com.internship.jobportal.model.contanst.MeetingStatus;
import com.internship.jobportal.validator.ValidEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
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
    @Future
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
    private Long candidateId;
    @ValidEnum(enumClass = InterviewType.class,
            message = "You must use the following types: OFFLINE, ONLINE")
    private InterviewType type;
    private String meetingLink;
    @ValidEnum(enumClass = MeetingStatus.class,
            message = "You must use the following status: SCHEDULED, ON_MEETING, COMPLETED, DELETED")
    private MeetingStatus status;
    private Long applicationId;

}


