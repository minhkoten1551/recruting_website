package com.internship.jobportal.dto.meeting;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MeetingQuestionDTO {
    private Long meetingID;
    private Long questionID;
    private String note;
    private int mark;
}

