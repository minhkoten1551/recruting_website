package com.intership.jobportal.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "job_post")
@NoArgsConstructor
@AllArgsConstructor
public class JobPost {
    @Id
    @Column(name = "id")
    @SequenceGenerator(
            name = "job_post_id_seq",
            sequenceName = "job_post_id_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "job_post_id_seq")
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

    @Column(name = "application_limit", nullable = false)
    private int applicationLimit;

    @Column(name = "employment_type", nullable = false)
    private String employmentType;

    @ManyToOne()
    @JoinColumn(name = "posted_by_recruiter_id", referencedColumnName = "id")
    private Account postedBy;

    @Column(name = "created_at", nullable = false)
    private LocalDate createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDate updatedAt;

    @ManyToMany
    @JoinTable(
            name = "job_post_tag",
            joinColumns = @JoinColumn(name = "job_post_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    @OnDelete(action = OnDeleteAction.CASCADE)
    private List<Tag> tags = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }

    public OfficeLocation getOfficeLocation() {
        return officeLocation;
    }

    public void setOfficeLocation(OfficeLocation officeLocation) {
        this.officeLocation = officeLocation;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getApplicationLimit() {
        return applicationLimit;
    }

    public void setApplicationLimit(int applicationLimit) {
        this.applicationLimit = applicationLimit;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public Account getPostedBy() {
        return postedBy;
    }

    public void setPostedBy(Account postedBy) {
        this.postedBy = postedBy;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof JobPost jobPost)) return false;
        return applicationLimit == jobPost.applicationLimit && Objects.equals(id, jobPost.id) && Objects.equals(jobTitle, jobPost.jobTitle) && Objects.equals(jobDescription, jobPost.jobDescription) && Objects.equals(officeLocation, jobPost.officeLocation) && Objects.equals(startDate, jobPost.startDate) && Objects.equals(endDate, jobPost.endDate) && Objects.equals(employmentType, jobPost.employmentType) && Objects.equals(postedBy, jobPost.postedBy) && Objects.equals(createdAt, jobPost.createdAt) && Objects.equals(updatedAt, jobPost.updatedAt) && Objects.equals(tags, jobPost.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, jobTitle, jobDescription, officeLocation, startDate, endDate, applicationLimit, employmentType, postedBy, createdAt, updatedAt, tags);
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