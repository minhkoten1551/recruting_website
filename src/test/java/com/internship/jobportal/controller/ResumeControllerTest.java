package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@WithMockUser(username = "fonku02", password = "Fonku2410", roles = {"ADMIN", "RECRUITER"})
class ResumeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void getResumeById() {
    }

    @Test
    void getAllResumesOfUser() {
    }

    @Test
    void saveResume() {
    }

    @Test
    void updateResume() {
    }

    @Test
    void viewResume() {
    }

    @Test
    void downloadResume() {
    }

    @Test
    void deleteResumeById() {
    }
}