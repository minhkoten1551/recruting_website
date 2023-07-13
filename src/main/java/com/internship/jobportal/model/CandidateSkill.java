package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

public class CandidateSkill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String skillID;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String candidateProfileID;

    private String skillLevel;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "CandidateProfile_id")
    private CandidateProfile candidateProfiles;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "Skill_id")
    private Skill skills;
}
