package com.internship.jobportal.model;

import com.internship.jobportal.model.candidate.Resume;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "profile")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Profile {
    // primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Foreign key
    private String firstName;
    private String lastName;
    private String contactNumber;
    private String userImageURL;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private boolean enabled;
    private String street;
    private String district;
    private String city;

    @Enumerated(EnumType.STRING)
    private Gender gender;
    public enum Gender {MALE, FEMALE}

    //relationship
    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CandidateSkill> candidateSkills;

    @OneToMany(mappedBy = "id.candidateProfileId", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EducationDetail> educationDetails;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExperienceDetail> experienceDetails;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Resume> resumes;

//    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<SavedJobPost> savedJobPosts;
}
