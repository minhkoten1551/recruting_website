package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Candidate Profile")
public class PotentialCandidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String candidateProfileID;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String recruiterID;

    // Potential Candidate - CandidateProfile
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "CandidateProfile_id")
    private CandidateProfile CandidateProfile;

    // Potential Candidate - Account
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "Account_id")
    private Account Accounts;
}
