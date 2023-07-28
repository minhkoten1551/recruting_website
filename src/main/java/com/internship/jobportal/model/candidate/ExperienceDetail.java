package com.internship.jobportal.model.candidate;

import com.internship.jobportal.model.candidate.Profile;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "experience_detail")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ExperienceDetail implements Serializable {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_profile_id")
    private Profile profile;

    @Column(name = "job_title", nullable = false)
    private String jobTitle;

    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "description")
    private String description;

}
