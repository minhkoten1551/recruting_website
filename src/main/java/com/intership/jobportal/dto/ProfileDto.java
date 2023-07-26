package com.internship.jobportal.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.internship.jobportal.model.Profile;
import com.internship.jobportal.model.candidate.Resume;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.List;

import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String contactNumber;
    private String userImageURL;
    private boolean enabled;
    private String street;
    private String district;
    private String city;
    private Profile.Gender gender;

    private List<CandidateSkillDto> candidateSkills;
    private List<EducationDetailDto> educationDetails;
    private List<ExperienceDetailDto> experienceDetails;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedDate;
}
