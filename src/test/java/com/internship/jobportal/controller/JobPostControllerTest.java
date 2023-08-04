package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.service.JobPostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class JobPostControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JobPostService jobPostService;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    private void setup() {
        mvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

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
    @WithMockUser(roles = {"ADMIN"})
    void testGetJobPostById() throws Exception {
        mvc.perform(get("/api/v1/job-posts/{id}", 5L))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.id").value(5L))
            .andExpect(jsonPath("$.data.employmentType").value("Part-time"))
            .andExpect(jsonPath("$.data.applicationLimit").value(50))
            .andExpect(jsonPath("$.data.jobDescription").value("No"))
            .andExpect(jsonPath("$.data.expectedSalary").value(10000));
    }

    @Test
    @WithMockUser(roles = {"CANDIDATE"})
    void testGetJobPost() throws Exception {
        mvc.perform(get("/api/v1/job-posts").contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"CANDIDATE"})
    void testFilterPost() throws Exception {
        mvc.perform(get("/api/v1/job-posts/filter?minSalary=10&?maxsalary=1000")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    /*---- Search Job Posts tests ----*/

    @Test
    @WithMockUser(roles = {"CANDIDATE"})
    void testSearchJobPostsWithoutCriteria() throws Exception {
        mvc.perform(get("/api/v1/job-posts/search").contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"CANDIDATE"})
    void testSearchJobPostsByKeyword() throws Exception {
        mvc.perform(get("/api/v1/job-posts/search?keyword=developer")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"CANDIDATE"})
    void testSearchJobPostsByLocation() throws Exception {
        mvc.perform(get("/api/v1/job-posts/search?location=city 1")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"CANDIDATE"})
    void testSearchJobPostsByEmploymentType() throws Exception {
        mvc.perform(get("/api/v1/job-posts/search?employmentType=full-time")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"CANDIDATE"})
    void testSearchJobPostsBySalary() throws Exception {
        mvc.perform(get("/api/v1/job-posts/search?salary=10000")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }
}