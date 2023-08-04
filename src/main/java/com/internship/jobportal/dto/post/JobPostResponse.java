package com.internship.jobportal.dto.post;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.TagDto;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobPostResponse implements Serializable {
    private Long id;
    private String jobTitle;
    private String jobDescription;
    private OfficeLocationDto officeLocation;
    private LocalDate startDate;
    private LocalDate endDate;
    private int applicationLimit;
    private int expectedSalary;
    private String employmentType;
    private String iconImageUrl;
    private AccountDto postedBy;
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime updatedDate;
    private List<TagDto> tags;
}