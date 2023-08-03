package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.service.JobPostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

@ExtendWith(SpringExtension.class)
@WebMvcTest(JobPostController.class)
class JobPostControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JobPostService jobPostService;

    @Operation(summary = "Get Job Post by ID Test", description = "Integration test to get job posts by ID.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "The final value is the same with the expected value."
            ),
            @ApiResponse(
                responseCode = "404",
                description = "The resource you were trying to reach is not found/not the same with the expected value"
            )
        }
    )
    @Test
    void testGetJobPostById() throws Exception {
        mvc.perform(get("api/v1/job-posts/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data").exists())
            .andExpect(jsonPath("$.data.id").value(1L))
            .andExpect(jsonPath("$.data.employmentType").value("Full-time"))
            .andExpect(jsonPath("$.data.applicationLimit").value(25))
            .andExpect(jsonPath("$.data.jobDescription").value("No"))
            .andExpect(jsonPath("$.data.expectedSalary").value(10000));
    }

    @Test
    void testFilterPost() throws Exception {
        mvc.perform(get("api/v1/filter"))
            .andExpect(status().isOk());
    }
}