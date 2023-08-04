package com.internship.jobportal.service;

import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.report.ReportDto;

public interface ReportService {
	/**
	 * This method is used to generate the overview report
	 *
	 * @return A ResponseTemplate containing the report data
	 */
	ResponseTemplate<ReportDto> generateOverviewReport();
}
