package com.internship.jobportal.model.post;

import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "job_post")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobPost implements Serializable {

    @Id
    @Column(name = "id")
    @SequenceGenerator(
        name = "job_post_id_seq",
        sequenceName = "job_post_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "job_post_id_seq")
    private Long id;

    @Column(name = "job_title", nullable = false)
    private String jobTitle;

    @Column(name = "job_description", nullable = false)
    private String jobDescription;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", referencedColumnName = "id")
    private OfficeLocation officeLocation;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "expected_salary", nullable = false)
    private int expectedSalary;

    @Column(name = "application_limit", nullable = false)
    private int applicationLimit;

    @Column(name = "employment_type", nullable = false)
    private String employmentType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "posted_by_recruiter_id", referencedColumnName = "id")
    private User postedBy;

    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDate createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDate updatedAt;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "job_post_tag",
        joinColumns = @JoinColumn(name = "job_post_id"),
        inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    @OnDelete(action = OnDeleteAction.CASCADE)
    private List<Tag> tags = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JobPost jobPost)) {
            return false;
        }
        return applicationLimit == jobPost.applicationLimit && Objects.equals(id, jobPost.id)
            && Objects.equals(jobTitle, jobPost.jobTitle) && Objects.equals(jobDescription,
            jobPost.jobDescription) && Objects.equals(officeLocation, jobPost.officeLocation)
            && Objects.equals(startDate, jobPost.startDate) && Objects.equals(endDate,
            jobPost.endDate)
            && Objects.equals(employmentType, jobPost.employmentType) && Objects.equals(postedBy,
            jobPost.postedBy) && Objects.equals(createdAt, jobPost.createdAt) && Objects.equals(
            updatedAt, jobPost.updatedAt) && Objects.equals(tags, jobPost.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, jobTitle, jobDescription, officeLocation, startDate, endDate,
            applicationLimit, employmentType, postedBy, createdAt, updatedAt, tags);
    }

    @Override
    public String toString() {
        return "JobPost{" +
            "id=" + id +
            ", jobTitle='" + jobTitle + '\'' +
            ", jobDescription='" + jobDescription + '\'' +
            ", officeLocation=" + officeLocation +
            ", startDate=" + startDate +
            ", endDate=" + endDate +
            ", applicationLimit=" + applicationLimit +
            ", employmentType='" + employmentType + '\'' +
            ", postedBy=" + postedBy +
            ", createdAt=" + createdAt +
            ", updatedAt=" + updatedAt +
            ", tags=" + tags +
            '}';
    }
}