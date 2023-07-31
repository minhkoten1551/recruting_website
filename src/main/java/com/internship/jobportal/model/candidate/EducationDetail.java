package com.internship.jobportal.model.candidate;

import com.internship.jobportal.model.candidate.Profile;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "education_detail")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class EducationDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_profile_id")
    private Profile profile;

    @Column(name = "degree_name", nullable = false)
    private String degreeName;

    @Column(name = "university_name", nullable = false)
    private String instituteUniversityName;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "completion_date")
    private LocalDate completionDate;

    @Column(name = "cgpa")
    private Float cgpa;
}
