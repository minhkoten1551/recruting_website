package com.internship.jobportal.controller;

import com.internship.jobportal.dto.report.ReportDto;
import com.internship.jobportal.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1//reports")
@RequiredArgsConstructor
public class ReportController {

	private final ReportService reportService;

	@GetMapping()
	public ResponseEntity<ReportDto> getApplicationReport() {
		ReportDto reportDto = reportService.generateOverviewReport();
		return ResponseEntity.ok(reportDto);
	}
}