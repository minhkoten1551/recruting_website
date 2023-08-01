package com.internship.jobportal.dto.post;

import com.internship.jobportal.validator.ValidEnum;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Pattern.Flag;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationStatusRequest {
	@Pattern(regexp = "NEW|REVIEWED|IN_PROGRESS|REJECTED|HIRED", flags = Flag.CASE_INSENSITIVE, message = "Invalid status value. Status must be one of 'NEW', 'REVIEWED', 'IN_PROGRESS', 'REJECTED', or 'HIRED'")
	private String status;
}
