package com.internship.jobportal.dto.candidate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResumeDto {

	private Long id;
	private String resumeName;
	private String fileName;
	private String filePath;
	private String viewUrl;
	private String fileFormat;
	private LocalDateTime createdDate;
	private LocalDateTime updatedDate;
}

