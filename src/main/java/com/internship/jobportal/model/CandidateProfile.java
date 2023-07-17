package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.internship.jobportal.model.cv.Application;
import jakarta.persistence.*;
import java.util.List;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails.Address;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Candidate Profile")

public class CandidateProfile {
    // primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Foreign key
    private String accountID;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String bioDescription;
    private LocalDate dateOfBirth;
    private String profileImageURL;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

    //relationship CandidateProfile - EducationDetail
    @JsonIgnore
    @OneToMany(mappedBy = "EducationDetail", cascade = CascadeType.ALL)
    private List<EducationDetail> educationDetails;

    //relationship CandidateProfile - ExperienceDetail;
    @JsonIgnore
    @OneToMany(mappedBy = "ExperienceDetail", cascade = CascadeType.ALL)
    private List<ExperienceDetail> experienceDetails;

    //relationship CandidateProfile - Resume
    @JsonIgnore
    @OneToMany(mappedBy = "Resume", cascade = CascadeType.ALL)
    private List<Resume> resumes;

    //relationship CandidateProfile - Blacklist
    @JsonIgnore
    @OneToMany(mappedBy = "CandidateBlacklist", cascade = CascadeType.ALL)
    private List<CandidateBlacklist> candidateBlacklists;

    //relationship CandidateProfile - potential Candidate
    @JsonIgnore
    @OneToMany(mappedBy = "PotentialCandidate", cascade = CascadeType.ALL)
    private List<PotentialCandidate> potentialCandidates;

    //relationship CandidateProfile - Application
    @JsonIgnore
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Application_id", referencedColumnName = "id")
    private Application Applications;

    //relationship CandidateProfile - Account
    @JsonIgnore
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Account_id", referencedColumnName = "id")
    private User user;
}

