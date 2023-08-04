package com.internship.jobportal.dto.post;

import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.post.JobPost;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationRequest {

	@NotNull(message = "JobPost ID cannot be null")
	private Long jobPostId;

	@NotNull(message = "Resume ID cannot be null")
	private Long resumeId;

	@Size(max = 1000, message = "Introduction cannot be longer than {max} characters")
	private String introduction;
}
