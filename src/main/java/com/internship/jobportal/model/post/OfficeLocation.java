package com.internship.jobportal.model.post;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "office_location")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OfficeLocation implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long id;
	@Column(name = "office_name")
	private String officeName;
	private String street;
	private String district;
	private String city;
	private String country;
	@Column(name = "created_at")
	@CreationTimestamp
	private LocalDateTime createdAt;
	@Column(name = "updated_at")
	@UpdateTimestamp
	private LocalDateTime updatedAt;

	@OneToMany(mappedBy = "officeLocation")
	private List<JobPost> jobPosts;

	@PreRemove
	private void preRemove() {
		for (JobPost jobPost : jobPosts) {
			jobPost.setOfficeLocation(null);
		}
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof OfficeLocation that)) {
			return false;
		}
		return Objects.equals(id, that.id) && Objects.equals(officeName,
			that.officeName) && Objects.equals(street, that.street)
			&& Objects.equals(district, that.district) && Objects.equals(city,
			that.city) && Objects.equals(country, that.country) && Objects.equals(
			createdAt, that.createdAt) && Objects.equals(updatedAt, that.updatedAt)
			&& Objects.equals(jobPosts, that.jobPosts);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, officeName, street, district, city, country, createdAt, updatedAt,
			jobPosts);
	}

	@Override
	public String toString() {
		return "OfficeLocation{" +
			"id=" + id +
			", officeName='" + officeName + '\'' +
			", street='" + street + '\'' +
			", district='" + district + '\'' +
			", city='" + city + '\'' +
			", country='" + country + '\'' +
			", createdAt=" + createdAt +
			", updatedAt=" + updatedAt +
			", jobPosts=" + jobPosts +
			'}';
	}
}
