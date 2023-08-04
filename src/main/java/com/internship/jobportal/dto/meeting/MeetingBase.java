package com.internship.jobportal.dto.meeting;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.internship.jobportal.model.contanst.InterviewType;
import com.internship.jobportal.model.contanst.MeetingStatus;
import com.internship.jobportal.validator.ValidEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public abstract class MeetingBase {
    private String title;
    @Schema(
            example = "12-03-2023"
    )
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate date;
    @Schema(
            example = "11:00"
    )
    @JsonFormat(pattern = "hh:mm")
    private LocalTime startHour;
    @Schema(
            example = "12:00"
    )
    @JsonFormat(pattern = "hh:mm")
    private LocalTime endHour;
    private String position;
    @ValidEnum(
            enumClass = InterviewType.class,
            message = "InterviewType must be in ['ONLINE', 'OFFLINE']"
    )
    private String type;
    @ValidEnum(
            enumClass = MeetingStatus.class,
            message = "InterviewType must be in ['SCHEDULED', 'ON_MEETING', 'COMPLETED', 'DELETED']"
    )
    private String status;
    private String meetingLink;
}
