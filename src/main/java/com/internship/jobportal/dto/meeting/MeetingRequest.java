package com.internship.jobportal.dto.meeting;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class MeetingRequest extends MeetingBase{
    private Long officeLocationId;
    private Long interviewerId;
    private Long candidateId;
    private Long applicationId;
}
