package com.internship.jobportal.model.meeting;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@IdClass(MeetingQuestionId.class)
@Table(name = "meeting_question")
public class MeetingQuestion {
    @Id
//    @ManyToOne
//    @JoinColumn(name = "question_id",referencedColumnName = "question_id")
    private Long questionId;
    @Id
//    @ManyToOne
//    @JoinColumn(name = "meeting_id",referencedColumnName = "meeting_id")
    private Long meetingId;
    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "mark")
    private int mark;
}
