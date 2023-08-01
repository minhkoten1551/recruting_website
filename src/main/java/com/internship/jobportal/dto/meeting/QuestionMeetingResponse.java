package com.internship.jobportal.dto.meeting;

import java.util.List;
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
public class QuestionMeetingResponse {
    private Long meetingId;
    private List<ShortQuestionResponse> listquestion;
}
