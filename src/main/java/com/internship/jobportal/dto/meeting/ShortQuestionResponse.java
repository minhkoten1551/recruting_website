package com.internship.jobportal.dto.meeting;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
//@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ShortQuestionResponse {
    private Long questionId;
    private String question;
    private String note;
    private int mark;
}
