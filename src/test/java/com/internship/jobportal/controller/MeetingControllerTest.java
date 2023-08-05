package com.internship.jobportal.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import com.internship.jobportal.dto.question.QuestionDto;
import com.internship.jobportal.dto.question.QuestionSheet;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.service.QuestionService;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.dto.profile.ProfileEmail;
import com.internship.jobportal.dto.question.MeetingQuestionDto;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.mapper.MeetingMapper;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.service.MeetingService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import com.internship.jobportal.mapper.MeetingMapper;
import com.internship.jobportal.service.MeetingService;
import com.internship.jobportal.service.QuestionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.MediaType;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class MeetingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MeetingService meetingService;

    @Autowired
    private MeetingMapper meetingMapper;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    private void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    @WithMockUser(roles = {"RECRUITER"})
    void testGetMeetings() throws Exception {
        mockMvc.perform(get("/api/v1/meetings/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"RECRUITER"})
    void testGetMeetingByDate() throws Exception {
        mockMvc.perform(get("/api/v1/meetings/date?date=2023-08-02")
            .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"RECRUITER"})
    void testGetMeetingByInterviewerId() throws Exception {
        mockMvc.perform(get("/api/v1/meetings/interviewer/{id}", 37L)
            .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"RECRUITER"})
    void testGetAllMeetings() throws Exception {
        mockMvc.perform(get("/api/v1/meetings")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"RECRUITER"})
    void testGetQuestionByMeetingId() throws Exception {
        mockMvc.perform(get("/api/v1/meetings/{meetingId}/questions", 1L)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }
}