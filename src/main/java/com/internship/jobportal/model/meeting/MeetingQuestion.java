package com.internship.jobportal.model.meeting;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Range;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "meeting_question")
public class MeetingQuestion {
    @EmbeddedId
    private MeetingQuestionId id;

    @ManyToOne(cascade = CascadeType.ALL)
    @MapsId("questionId") // in embeddable id
    @JoinColumn(
            name = "question_id",
            foreignKey = @ForeignKey(name = "question_fk")
    )
    private Question question;

    @ManyToOne(cascade = CascadeType.ALL)
    @MapsId("meetingId") // in embeddable id
    @JoinColumn(
            name = "meeting_id",
            foreignKey = @ForeignKey(name = "meeting_fk")
    )
    private Meeting meeting;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "mark")
    @Range(min = 0, max=100)
    private Integer mark;
}
