package com.internship.jobportal.model.cv;

import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.model.meeting.Status;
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id", referencedColumnName = "id")
    private Status status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public Application(JobPostResponse jobPost, ResumeDto resume) {

    }
}

