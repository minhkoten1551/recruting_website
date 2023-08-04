package com.internship.jobportal.dto.question;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.internship.jobportal.dto.question.QuestionDto;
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
public class MeetingQuestionDto {
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long questionID;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @JsonUnwrapped
    private QuestionDto question;
    private String note;
    private Integer mark;
}

