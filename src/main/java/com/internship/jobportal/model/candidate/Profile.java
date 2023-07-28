package com.internship.jobportal.model.candidate;

import com.internship.jobportal.model.contanst.Gender;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "profile")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Profile implements Serializable {
    // primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Foreign key
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "date_of_birth")
    private LocalDate dob;

    @Column(name = "contact_number")
    private String contactNumber;

    @Column(name = "image_url")
    private String userImageURL;

    @CreationTimestamp
    private LocalDateTime createdDate;

    @UpdateTimestamp
    private LocalDateTime updatedDate;
    private boolean enabled = true;
    private String street;
    private String district;
    private String city;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    //relationship
    @OneToMany(mappedBy = "skillDescription")
    private List<CandidateSkill> candidateSkills;

    @OneToMany(mappedBy = "degreeName")
    private List<EducationDetail> educationDetails;

    @OneToMany(mappedBy = "jobTitle")
    private List<ExperienceDetail> experienceDetails;

    @OneToMany(mappedBy = "resume")
    private List<Resume> resumes;

//    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<SavedJobPost> savedJobPosts;
}
