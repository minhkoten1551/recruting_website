package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "ExperienceDetail")

public class ExperienceDetail{
    //primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String candidateProfileID;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String jobTitle;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String companyName;

    private LocalDate startDate;
    private LocalDate endDate;
    private String jobLocationCity;
    private String jobLocationCountry;
    private String description;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "CandidateProfile_id")
    private CandidateProfile candidateProfiles;
}