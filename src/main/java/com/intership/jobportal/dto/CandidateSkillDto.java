package com.internship.jobportal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateSkillDto {
    private Long candidateProfileId;
    private String skillDescription;
    private String toolDescription;
}
