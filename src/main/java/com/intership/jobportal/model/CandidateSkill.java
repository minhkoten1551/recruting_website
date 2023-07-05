package com.intership.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class CandidateSkill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String skillID;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String candidateProfileID;

    private String skillLevel;
    private String skillID;
    private String candidateProfileID;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "Skill")
    private CandidateSkill Skill;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "CandidateProfile")
    private CandidateSkill candidateSkill;

}
