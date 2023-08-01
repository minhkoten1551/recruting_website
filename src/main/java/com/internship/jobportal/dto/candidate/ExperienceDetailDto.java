package com.internship.jobportal.dto.candidate;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExperienceDetailDto {
    private String jobTitle;
    private String companyName;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
}
