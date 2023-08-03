package com.internship.jobportal.model.candidate;

import static jakarta.persistence.FetchType.EAGER;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.contanst.Gender;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "profile")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Profile implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @DateTimeFormat(pattern="dd/MM/yyyy")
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

    @ManyToMany(fetch = FetchType.LAZY, targetEntity = CandidateSkill.class)
    @JoinTable(
        name = "profile_skill",
        joinColumns = @JoinColumn(name = "profile_id"),
        inverseJoinColumns = @JoinColumn(name = "candidate_skill_id")
    )
    private List<CandidateSkill> candidateSkills;

    @ManyToMany(fetch = FetchType.LAZY, targetEntity = EducationDetail.class)
    @JoinTable(
        name = "profile_education",
        joinColumns = @JoinColumn(name = "profile_id"),
        inverseJoinColumns = @JoinColumn(name = "education_detail_id")
    )
    private List<EducationDetail> educationDetails;

    @ManyToMany(fetch = FetchType.LAZY, targetEntity = ExperienceDetail.class)
    @JoinTable(
        name = "profile_experience_detail",
        joinColumns = @JoinColumn(name = "profile_id"),
        inverseJoinColumns = @JoinColumn(name = "experience_detail_id")
    )
    private List<ExperienceDetail> experienceDetails;

    @OneToMany(fetch = FetchType.LAZY, targetEntity = Resume.class)
    @JoinTable(
        name = "profile_resume",
        joinColumns = @JoinColumn(name = "profile_id"),
        inverseJoinColumns = @JoinColumn(name = "resume_id")
    )
    private List<Resume> resumes;

    @OneToOne(fetch = EAGER)
    @JoinColumn(name = "user_id")
    private User user;

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, dob, contactNumber, userImageURL, createdDate, updatedDate,
            enabled, street, district, city, gender, candidateSkills, educationDetails, experienceDetails, resumes);
    }

    public String toString() {
        return "Profile{ " +
            "id=" + id +
            ", firstName=" + firstName +
            ", lastName=" + lastName +
            ", dob=" + dob +
            ", contactNumber=" + contactNumber +
            ", userImageURL=" + userImageURL +
            ", createdDate=" + createdDate +
            ", updatedDate=" + updatedDate +
            ", enabled=" + enabled +
            ", street=" + street +
            ", district=" + district +
            ", city=" + city +
            ", gender=" + gender +
            ", candidateSkills=" + candidateSkills +
            ", educationDetails=" + educationDetails +
            ", experienceDetails=" + experienceDetails +
            ", resumes=" + resumes +
            "}";
    }
}
