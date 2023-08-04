package com.internship.jobportal.dto.question;

import java.util.List;

import com.internship.jobportal.dto.question.QuestionDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class QuestionSheet {
    private Long meetingId;
    private List<MeetingQuestionDto> questions;
}
