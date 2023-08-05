package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;
import com.internship.jobportal.dto.report.ReportDto;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.service.ReportService;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.HttpStatus;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@WithMockUser(username = "fonku02", password = "Fonku2410", roles = {"ADMIN", "RECRUITER"})
class ReportControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ReportService reportService;

    @Test
    void getApplicationReport() throws Exception {
        ReportDto reportDto = new ReportDto();

        Map<String, Map<ApplicationStatus, Integer>> applicationStatusChart = new HashMap<>();

        reportDto.setApplicationStatusInLast7DaysChart(applicationStatusChart);

        ResponseTemplate<ReportDto> responseTemplate = ResponseTemplate.<ReportDto>builder()
            .code(HttpStatus.OK.value())
            .messages("Report generated successfully")
            .data(reportDto)
            .build();

        when(reportService.generateOverviewReport()).thenReturn(responseTemplate);

        mockMvc.perform(get("/api/v1/reports"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code", is(HttpStatus.OK.value())))
            .andExpect(jsonPath("$.messages", contains("Report generated successfully")))
            .andExpect(jsonPath("$.data.applicationStatusInLast7DaysChart", is(applicationStatusChart)));

        verify(reportService).generateOverviewReport();
    }
}