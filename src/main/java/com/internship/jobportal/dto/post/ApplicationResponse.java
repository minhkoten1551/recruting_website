package com.internship.jobportal.dto.post;

import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.post.JobPost;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponse {
    private Long Id;
    private JobPost jobPostId;
    private Resume resumeId;
    private ApplicationStatus status;
}
