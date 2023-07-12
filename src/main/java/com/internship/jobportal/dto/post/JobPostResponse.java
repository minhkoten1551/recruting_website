package com.internship.jobportal.dto.post;

<<<<<<<< HEAD:src/main/java/com/internship/jobportal/dto/post/JobPostResponse.java
import com.internship.jobportal.dto.AccountDto;
========
import com.internship.jobportal.dto.UserDto;
>>>>>>>> 48d2b51b42277dec2acff2be7a75b6a5025b606e:src/main/java/com/internship/jobportal/dto/post/JobPostResponseDto.java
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
    private UserDto postedBy;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private List<TagDto> tags;
}