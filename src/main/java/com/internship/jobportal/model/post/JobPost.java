package com.internship.jobportal.model.post;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.User;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
	name = "job_post",
	uniqueConstraints = @UniqueConstraint(
		name = "jobPost_pk",
		columnNames = "id"))
public class
JobPost implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "job_title", nullable = false, columnDefinition = "TEXT")
	private String jobTitle;

	@Column(name = "job_description", nullable = false, columnDefinition = "TEXT")
	private String jobDescription;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location_id", referencedColumnName = "id")
	private OfficeLocation officeLocation;

	@JsonFormat(pattern = "dd-MM-yyyy")
	@Column(name = "start_date", nullable = false)
	private LocalDate startDate;

	@JsonFormat(pattern = "dd-MM-yyyy")
	@Column(name = "end_date", nullable = false)
	private LocalDate endDate;

	@Column(name = "expected_salary", nullable = false)
	private int expectedSalary;

	@Column(name = "application_limit", nullable = false)
	private int applicationLimit;

	@Column(name = "employment_type", nullable = false)
	private String employmentType;

	@Column(name = "icon_image")
	private String iconImage;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "posted_by_recruiter_id", referencedColumnName = "id")
	private User postedBy;

	@Column(name = "created_date", nullable = false)
	@CreationTimestamp
	private LocalDateTime createdDate;

	@Column(name = "updated_date", nullable = false)
	@UpdateTimestamp
	private LocalDateTime updatedDate;

	@ManyToMany(fetch = FetchType.EAGER, targetEntity = Tag.class, cascade = {CascadeType.MERGE, CascadeType.DETACH})
	@JoinTable(
		name = "job_post_tag",
		joinColumns = @JoinColumn(name = "job_post_id"),
		inverseJoinColumns = @JoinColumn(name = "tag_id",
			foreignKey = @ForeignKey(name = "post_tag_fk"))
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
		return expectedSalary == jobPost.expectedSalary
			&& applicationLimit == jobPost.applicationLimit
			&& Objects.equals(id, jobPost.id) && Objects.equals(jobTitle,
			jobPost.jobTitle) && Objects.equals(jobDescription, jobPost.jobDescription)
			&& Objects.equals(officeLocation, jobPost.officeLocation)
			&& Objects.equals(startDate, jobPost.startDate) && Objects.equals(
			endDate, jobPost.endDate) && Objects.equals(employmentType,
			jobPost.employmentType) && Objects.equals(iconImage, jobPost.iconImage)
			&& Objects.equals(postedBy, jobPost.postedBy) && Objects.equals(
			createdDate, jobPost.createdDate) && Objects.equals(updatedDate,
			jobPost.updatedDate) && Objects.equals(tags, jobPost.tags);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, jobTitle, jobDescription, officeLocation, startDate, endDate,
			expectedSalary, applicationLimit, employmentType, iconImage, postedBy, createdDate,
			updatedDate, tags);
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
			", expectedSalary=" + expectedSalary +
			", applicationLimit=" + applicationLimit +
			", employmentType='" + employmentType + '\'' +
			", iconImage='" + iconImage + '\'' +
			", postedBy=" + postedBy +
			", createdDate=" + createdDate +
			", updatedDate=" + updatedDate +
			", tags=" + tags +
			'}';
	}

}