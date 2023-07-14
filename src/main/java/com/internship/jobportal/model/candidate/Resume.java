package com.internship.jobportal.model.candidate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    @Column(name = "file_name", nullable = false)
    private String fileName;
    @Column(name = "file_url", nullable = false, unique = true)
    private String fileUrl;
    @Column(name = "candidate_profile_id", nullable = false)
    private Long candidateProfileId;
    @Column(name = "file_format", nullable = false)
    private String fileFormat;
    @Column(name = "upload_date", nullable = false)
    private LocalDate uploadDate;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Resume resume)) {
            return false;
        }
        return Objects.equals(id, resume.id) && Objects.equals(fileName,
            resume.fileName) && Objects.equals(fileUrl, resume.fileUrl)
            && Objects.equals(fileFormat, resume.fileFormat) && Objects.equals(
            uploadDate, resume.uploadDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fileName, fileUrl, fileFormat, uploadDate);
    }

    @Override
    public String toString() {
        return "Resume{" +
            "id=" + id +
            ", fileName='" + fileName + '\'' +
            ", fileUrl='" + fileUrl + '\'' +
            ", fileFormat='" + fileFormat + '\'' +
            ", uploadDate=" + uploadDate +
            '}';
    }
}
