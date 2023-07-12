package com.internship.jobportal.dto.post;

import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.TagDto;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobPostResponseDto implements Serializable {

    private Long id;
    private String jobTitle;
    private String jobDescription;
    private OfficeLocationDto officeLocation;
    private LocalDate startDate;
    private LocalDate endDate;
    private int applicationLimit;
    private int expectedSalary;
    private String employmentType;
    private AccountDto postedBy;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private List<TagDto> tags;
}