package com.internship.jobportal.dto.post;

import com.fasterxml.jackson.annotation.JsonProperty;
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
public class ApplicationRequest {
    @JsonProperty("job_post_id")
    private Long jobPostId; // JobPost
    @JsonProperty("resume_id")
    private Long resumeId; // Resume
    private ApplicationStatus status;

}
