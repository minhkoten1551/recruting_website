package com.internship.jobportal.dto.post;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.post.JobPost;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponse {
    private Long id;
    private Long jobPostId;
    private ApplicationStatus status;
    private String introduction;
    private ResumeDto resume;
    private ProfileDto candidate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
