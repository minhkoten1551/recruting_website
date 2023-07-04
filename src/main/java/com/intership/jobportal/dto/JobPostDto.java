package com.intership.jobportal.dto;

import com.intership.jobportal.model.Account;
import com.intership.jobportal.model.OfficeLocation;
import com.intership.jobportal.model.Tag;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@AllArgsConstructor
public class JobPostDto implements Serializable {
    private Long id;
    private String jobTitle;
    private String jobDescription;
//    private OfficeLocation officeLocation;
    private LocalDate startDate;
    private LocalDate endDate;
    private int applicationLimit;
    private int expectedSalary;
    private String employmentType;
    private Account postedBy;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private List<TagDto> tags;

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

//    public OfficeLocation getOfficeLocation() {
//        return officeLocation;
//    }
//
//    public void setOfficeLocation(OfficeLocation officeLocation) {
//        this.officeLocation = officeLocation;
//    }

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

    public int getExpectedSalary() {
        return expectedSalary;
    }

    public void setExpectedSalary(int expectedSalary) {
        this.expectedSalary = expectedSalary;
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

    public List<TagDto> getTags() {
        return tags;
    }

    public void setTags(List<TagDto> tags) {
        this.tags = tags;
    }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof JobPostDto)) return false;
//        JobPostDto that = (JobPostDto) o;
//        return applicationLimit == that.applicationLimit && expectedSalary == that.expectedSalary && Objects.equals(id, that.id) && Objects.equals(jobTitle, that.jobTitle) && Objects.equals(jobDescription, that.jobDescription) && Objects.equals(officeLocation, that.officeLocation) && Objects.equals(startDate, that.startDate) && Objects.equals(endDate, that.endDate) && Objects.equals(employmentType, that.employmentType) && Objects.equals(postedBy, that.postedBy) && Objects.equals(createdAt, that.createdAt) && Objects.equals(updatedAt, that.updatedAt) && Objects.equals(tags, that.tags);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, jobTitle, jobDescription, officeLocation, startDate, endDate, applicationLimit, expectedSalary, employmentType, postedBy, createdAt, updatedAt, tags);
//    }
}








