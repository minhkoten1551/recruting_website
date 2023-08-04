package com.internship.jobportal.model.meeting;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.internship.jobportal.model.contanst.Category;
import com.internship.jobportal.model.contanst.Difficulty;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "question")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "question", nullable = false, columnDefinition = "TEXT", unique = true)
    private String question;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @CreationTimestamp
    private LocalDate createDate;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @UpdateTimestamp
    private LocalDate updateDate;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "question", fetch = FetchType.EAGER)
    private Set<MeetingQuestion> meetings;
}
