package com.internship.jobportal.dto.post;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobPostRequest implements Serializable {

    private String jobTitle;
    private String jobDescription;
    private OfficeLocationDto officeLocation;
    private LocalDate startDate;
    private LocalDate endDate;
    private int applicationLimit;
    private int expectedSalary;
    private String employmentType;
    private List<Long> tagIds;

}