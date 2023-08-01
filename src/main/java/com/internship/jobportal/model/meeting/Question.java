package com.internship.jobportal.model.meeting;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.internship.jobportal.model.contanst.Category;
import com.internship.jobportal.model.contanst.Difficulty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "Question")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id")
    private Long id;
    @Column(name = "question", nullable = false, columnDefinition = "TEXT")
    private String question;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate createDate;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate updateDate;

//    @OneToMany(mappedBy = "question")
//    private Set<MeetingQuestion> meetingQuestionSet;
}
