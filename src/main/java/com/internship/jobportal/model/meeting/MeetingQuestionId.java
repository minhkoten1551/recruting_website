package com.internship.jobportal.model.meeting;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class MeetingQuestionId implements Serializable {
    private Long questionId;
    private Long meetingId;

    @Override
    public boolean equals (Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MeetingQuestionId meetingQuestionId)) {
            return false;
        }
        return Objects.equals(questionId, meetingQuestionId.questionId)
            && Objects.equals(meetingId, meetingQuestionId.meetingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(questionId, meetingId);
    }
}
