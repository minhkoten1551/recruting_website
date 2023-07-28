package com.internship.jobportal.dto.candidate;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EducationDetailDto {
    private String degreeName;
    private String instituteUniversityName;
    private float cgpa;
    private LocalDate startDate;
    private LocalDate completionDate;
}
