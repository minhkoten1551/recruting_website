package com.internship.jobportal.dto.meeting;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MeetingRequest extends MeetingBase{
    private Long officeLocationId;
    private Long interviewerId;
    private Long candidateId;
    private Long applicationId;
}
