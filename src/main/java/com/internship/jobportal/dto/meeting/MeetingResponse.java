package com.internship.jobportal.dto.meeting;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.internship.jobportal.dto.ProfileEmail;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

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

    @JsonProperty(access =  JsonProperty.Access.READ_ONLY)
    private Long id;
    private OfficeLocationDto officeLocation;
    private String title;
    @Schema(
            example="12-03-2023"
            )
    @JsonFormat(pattern="dd-MM-yyyy")
    private LocalDate date;
    private String position;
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
    private ProfileEmail interviewer;
    @JsonProperty(access =  JsonProperty.Access.READ_ONLY)
    private ProfileEmail assignedBy;
    private ProfileEmail candidate;
    private ApplicationDto application;
    private InterviewType type;
    private String meetingLink;
    private MeetingStatus status;
}

