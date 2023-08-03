package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.service.JobPostService;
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

    @Test
    void getJobPostById() throws Exception {
        JobPostResponse jobPostResponse = new JobPostResponse();

        mvc.perform(get("api/v1/job-posts/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data").exists())
            .andExpect(jsonPath("$.data.id").value(1L))
            .andExpect(jsonPath("$.data.employmentType").value("Full-time"));
    }

    @Test
    void filterPost() {
    }
}