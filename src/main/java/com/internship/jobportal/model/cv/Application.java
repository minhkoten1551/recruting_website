package com.internship.jobportal.model.cv;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.candidate.Resume;

import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import jakarta.persistence.*;
import com.internship.jobportal.model.post.JobPost;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "application",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"job_post_id", "candidate_id"}, name = "unique_application")
    }
)
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_post_id", referencedColumnName = "id")
    private JobPost jobPost;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id", referencedColumnName = "id")
    private User candidate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id", referencedColumnName = "id")
    private Resume resume;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ApplicationStatus status;

    @Column(name = "introduction", columnDefinition = "TEXT")
    private String introduction;

//    @Column(name = "resume_file_path",nullable = false, columnDefinition = "TEXT")
//    private String resumeFilePath;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

}
