package com.internship.jobportal.model.candidate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "resume")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Resume {

	@Id
	@SequenceGenerator(
		name = "resume_sequence_id",
		sequenceName = "resume_sequence_id",
		allocationSize = 1
	)
	@GeneratedValue(
		strategy = GenerationType.SEQUENCE,
		generator = "resume_sequence_id"
	)
	private Long id;

	@Column(name = "resume_name", nullable = false, columnDefinition = "TEXT")
	private String resumeName;

	@Column(name = "file_name", nullable = false, columnDefinition = "TEXT")
	private String fileName;

	@Column(name = "file_url", nullable = false, unique = true)
	private String filePath;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "candidate_profile_id", nullable = false)
	private Profile candidateProfile;

	@Column(name = "file_format", nullable = false)
	@JsonIgnore
	private String fileFormat;

	@Column(name = "created_date", nullable = false)
	@CreationTimestamp
	private LocalDateTime createdDate;

	@Column(name = "updated_date", nullable = false)
	@UpdateTimestamp
	private LocalDateTime updatedDate;

	@Column(name = "is_deleted")
	private boolean deleted = false;

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Resume resume)) {
			return false;
		}
		return Objects.equals(id, resume.id) && Objects.equals(resumeName,
			resume.resumeName) && Objects.equals(fileName, resume.fileName)
			&& Objects.equals(filePath, resume.filePath) && Objects.equals(
			candidateProfile, resume.candidateProfile) && Objects.equals(fileFormat,
			resume.fileFormat) && Objects.equals(createdDate, resume.createdDate)
			&& Objects.equals(updatedDate, resume.updatedDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, resumeName, fileName, filePath, candidateProfile, fileFormat,
			createdDate, updatedDate);
	}

	@Override
	public String toString() {
		return "Resume{" +
			"id=" + id +
			", resumeName='" + resumeName + '\'' +
			", fileName='" + fileName + '\'' +
			", fileUrl='" + filePath + '\'' +
			", candidateProfileId=" + candidateProfile +
			", fileFormat='" + fileFormat + '\'' +
			", createdDate=" + createdDate +
			", updatedDate=" + updatedDate +
			'}';
	}
}
