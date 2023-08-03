package com.internship.jobportal.dto.report;

import com.internship.jobportal.model.contanst.ApplicationStatus;
import java.util.List;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReportDto {
	private Map<String, Map<ApplicationStatus, Integer>> applicationStatusInLast7DaysChart;
	private Map<String, Map<ApplicationStatus, Integer>> jobPostStatusChart;
	private Map<String, Integer> hourlyApplicationChart;
	private Map<String, Map<ApplicationStatus, Integer>> monthlyApplicationStatusChart;
}