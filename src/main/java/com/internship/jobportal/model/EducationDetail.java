package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Education Details")
public class EducationDetail{
    //primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String candidateProfileID;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String degreeName;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String instituteUniversityName;

    private LocalDate startDate;
    private LocalDateTime completionDate;
    private Float cgpa; // Cumulative GPA

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "CandidateProfile_id")
    private CandidateProfile CandidateProfiles;
}