package com.internship.jobportal.dto.post;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationStatusRequest {
	@Pattern(regexp = "NEW|IN_PROGRESS|REJECTED|HIRED", message = "Invalid status value. Status must be one of 'NEW', 'IN_PROGRESS', 'REJECTED', 'HIRED'")
	private String status;
}
