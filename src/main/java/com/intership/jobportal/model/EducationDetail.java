package com.internship.jobportal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "education_detail")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Embeddable
public class EducationDetail {
    @EmbeddedId
    private EducationDetailId id;
    public static class EducationDetailId implements Serializable {
        private Long candidateProfileId;
        private String degreeName;
        private String instituteUniversityName;
    }
    private LocalDate startDate;
    private LocalDate completionDate;
    private float cgpa;

    //relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidateProfileId")
    private Profile profile;
}
