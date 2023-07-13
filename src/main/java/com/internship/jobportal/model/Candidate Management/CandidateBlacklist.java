package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "CandidateBlacklist")

public class CandidateBlacklist {
    // primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Foreign key
    private String candidateProfileID;
    private String description;
    private LocalDateTime createdDate;

    //relationship CandidateProfile - CandidateBlackList
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "CandidateProfile_id")
    private CandidateProfile candidateProfiles;

    // Candidate Blacklist - Account
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "Account_id")
    private Account accounts;
}