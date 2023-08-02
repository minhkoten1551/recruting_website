package com.internship.jobportal.service;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.report.ReportDto;

public interface ReportService {
	ResponseTemplate<ReportDto> generateOverviewReport();
}
