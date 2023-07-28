package com.internship.jobportal.model.cv;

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
@Table(name = "application")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_post_id")
    private JobPost jobPost;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id")
    private Resume resume;

    @JoinColumn(name = "created_at")
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus status;

    public Application(JobPostResponse jobPost, ResumeDto resume) {

    }
}
