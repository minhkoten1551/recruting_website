package com.internship.jobportal.dto.application;

import com.internship.jobportal.model.candidate.Resume;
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
    private JobPost jobPostId;
    private Resume resumeId;
}
