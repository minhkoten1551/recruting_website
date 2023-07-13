package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.internship.jobportal.model.cv.Application;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Resume")

public class Resume {
    // primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Foreign key
    private String candidateProfileID;
    private String fileName;
    private String fileUrl;
    private String fileFormat;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

    //relationship Resume - CandidateProfile
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "candidateProfile_id")
    private CandidateProfile candidateProfile;

    //relationship Resume - Application
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "Application_id")
    private Application applications;

}