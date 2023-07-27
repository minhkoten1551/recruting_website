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
public class ApplicationResponse implements Serializable {
    private Long Id;
    private JobPost jobPostId;
    private Resume ResumeId;
    private StatusDto statusDto;

}
