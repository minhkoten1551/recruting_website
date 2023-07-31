package com.internship.jobportal.dto.post;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationStatusResponse {
	private Long id;
	private Long jobPostId;
	private Long resumeId;
	private Long candidateId;
	private ApplicationStatus status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
