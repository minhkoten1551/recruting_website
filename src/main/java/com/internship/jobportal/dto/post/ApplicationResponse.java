package com.internship.jobportal.dto.post;

import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.profile.ProfileEmail;
import com.internship.jobportal.dto.resume.ResumeDto;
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
public class ApplicationResponse {
    private Long id;
    private Long jobPostId;
    private ApplicationStatus status;
    private String introduction;
    private ResumeDto resume;
    private ProfileEmail candidate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
