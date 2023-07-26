package com.internship.jobportal.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Entity
@Getter
@Setter
@Table(name = "candidate_skill")
public class CandidateSkill {
    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long candidateProfileId;

    // Foreign keys
    private String skillDescription;
    private String toolDescription;

    //relationship
    @ManyToOne
    @JoinColumn(name = "profile_id")
    private Profile profile;
}