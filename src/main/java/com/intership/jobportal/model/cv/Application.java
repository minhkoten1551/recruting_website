package com.intership.jobportal.model.cv;

import com.intership.jobportal.model.cv.CV;
import jakarta.persistence.*;
import com.intership.jobportal.model.post.JobPost;
@Entity
@Table(name = "application")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_post_id")
    private JobPost jobPost;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cv_id")
    private CV cv;

}
