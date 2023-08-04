package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.mapper.ApplicationMapper;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.service.ApplicationService;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@WithMockUser(username = "fonku02", password = "Fonku2410", roles = {"ADMIN", "RECRUITER","CAMDIDATE"})
class ApplicationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private ApplicationMapper applicationMapper;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    private void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    @WithMockUser
    void testGetApplications() throws Exception {
        List<Application> applications = new ArrayList<>();

        applications.add(new Application());
        applications.add(new Application());

        Mockito.when(applicationService.getApplications("NEW", 1, 10))
            .thenReturn((PaginatedResponseTemplate<List<ApplicationResponse>>) applications);

        mockMvc.perform(get("/api/v1/applications"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content.length()").value(2));
    }

    @Test
    @WithMockUser
    void testGetApplicationById() throws Exception {
        mockMvc.perform(get("/api/v1/applications/{id}", new Object[] {1L}))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.id").value(1L));
    }

    @Test
    @WithMockUser
    void testCreateApplication() throws Exception {
        ApplicationRequest request = new ApplicationRequest();
        request.setJobPostId(3L);
        request.setResumeId(1L);
        request.setIntroduction("Hello");

        Application application = applicationMapper.requestToApplication(request);

        ObjectMapper mapper = new ObjectMapper();

        Mockito.when(applicationService.createApplication(request))
            .thenReturn(new ResponseTemplate<ApplicationResponse>(
                201, "Successfully applied", applicationMapper.applicationToResponse(application)));

        mockMvc.perform(post("/api/v1/applications/apply")
            .contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(request)))
            .andExpect(status().isCreated());

    }

    @Test
    void testUpdateApplicationStatus() {
    }

    @Test
    void deleteApplication() {
    }

    @Test
    void getApplicationsByCandidateId() {
    }

    @Test
    void getApplicationsByJobPostId() {
    }
}