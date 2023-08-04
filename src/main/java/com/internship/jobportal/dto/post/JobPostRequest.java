package com.internship.jobportal.dto.post;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class JobPostRequest implements Serializable {

	@NotBlank(message = "Job title is required")
	@Size(max = 100, message = "Job title must be at most 100 characters")
	private String jobTitle;

	@NotBlank(message = "Job description is required")
	private String jobDescription;

	@NotNull(message = "Office location ID is required")
	private Long officeLocationId;

	@NotNull(message = "Start date is required")
	@FutureOrPresent(message = "Start date must be in the future or today")
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate startDate;

	@Future(message = "End date must be in the future")
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate endDate;

	@Min(value = 1, message = "Application limit must be at least 1")
	private int applicationLimit;

	@Min(value = 1, message = "Expected salary must be at least 1")
	private int expectedSalary;

	@NotBlank(message = "Employment type is required")
	private String employmentType;

	private List<Long> tagIds;
}