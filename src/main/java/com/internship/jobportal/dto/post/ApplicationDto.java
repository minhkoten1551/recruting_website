package com.internship.jobportal.dto.post;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.internship.jobportal.dto.ProfileEmail;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationDto {
    private Long id;
    private JobPostResponse jobPost;
    private ApplicationStatus status;
    private String introduction;
    private ResumeDto resume;
    private ProfileEmail candidate;
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime createdAt;
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime updatedAt;
}
