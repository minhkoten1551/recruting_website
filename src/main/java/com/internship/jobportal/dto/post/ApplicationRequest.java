package com.internship.jobportal.dto.post;

import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.post.JobPost;
import java.io.Serializable;
import com.internship.jobportal.dto.StatusDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationRequest implements Serializable {
    private JobPost jobPostId; // Long
    private Resume resumeId; // Long
    private StatusDto statusDto;
}