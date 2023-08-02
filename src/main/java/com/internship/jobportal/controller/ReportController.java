package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.report.ReportDto;
import com.internship.jobportal.exception.ErrorDetail;
import com.internship.jobportal.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

	@Operation(
		summary = "Get application report",
		description = "Retrieve the application report data, the data field of the response contains ReportDto object",
		responses = {
			@ApiResponse(responseCode = "200", description = "Report retrieved",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReportDto.class))),
			@ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDetail.class)))
		}
	)
	@GetMapping()
	public ResponseEntity<ResponseTemplate<ReportDto>> getApplicationReport() {
		ResponseTemplate<ReportDto> response = reportService.generateOverviewReport();
		return ResponseEntity.ok(response);
	}
}