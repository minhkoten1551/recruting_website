package com.internship.jobportal.model;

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
public class ExperienceDetail {

    @EmbeddedId
    private ExperienceDetailId id;

    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
    @Embeddable
    public static class ExperienceDetailId implements Serializable {
        private Long candidateProfileId;
        private String jobTitle;
        private String companyName;
    }

    // Relationship with Profile class
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "candidateProfileId", referencedColumnName = "candidateProfileId"),
            @JoinColumn(name = "jobTitle", referencedColumnName = "jobTitle"),
            @JoinColumn(name = "companyName", referencedColumnName = "companyName")
    })
    private Profile profile;
}
