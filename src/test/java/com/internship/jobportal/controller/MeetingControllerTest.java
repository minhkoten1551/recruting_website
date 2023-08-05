package com.internship.jobportal.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@WithMockUser(username = "fonku02", password = "Fonku2410", roles = {"ADMIN", "RECRUITER"})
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
    private void setup(){
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    @WithMockUser
    void testGetMeetings() throws Exception{
        List<Meeting> meetings = new ArrayList<>();

        meetings.add(new Meeting());
        meetings.add(new Meeting());

//        Mockito.when(meetingService.getAllMeetings(1, 10))
//            .thenReturn(new PaginatedResponseTemplate<List<MeetingResponse>>(meetings));
//
//        mockMvc.perform(get("/api/v1/meetings"))
//            .andExpect(status().isOk())
//            .andExpect(jsonPath("$.content.length()").value(2));
        Pageable pageable = PageRequest.of(0, 10);

        Mockito.when(meetingService.getAllMeetings(
            Mockito.any(UserDetails.class), Mockito.eq(pageable)))
            .thenReturn(meetings);

        mockMvc.perform(get("/api/v1/meetings"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content.length()").value(2));
    }

    @Test
    @WithMockUser
    void testGetMeetingByDate() throws Exception{
        List<MeetingResponse> meetings = new ArrayList<>();
        meetings.add(new MeetingResponse(1L,
            new OfficeLocationDto(), new ProfileEmail(),
            new ProfileEmail(), new ProfileEmail(),
            new ApplicationDto()
            ));
        meetings.add(new MeetingResponse(
            2L,
            new OfficeLocationDto(), new ProfileEmail(),
            new ProfileEmail(), new ProfileEmail(),
            new ApplicationDto()
        ));

        LocalDate date = LocalDate.now();
        Mockito.when(meetingService.getMeetingByDate(Mockito.eq(date)))
            .thenReturn(meetings);

        mockMvc.perform(get("/api/v1/meetings/date")
                .param("date", date.toString()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser
    void testGetMeetingByInterviewerId() throws Exception {
        List<MeetingResponse> meetings = new ArrayList<>();
        meetings.add(new MeetingResponse(1L,
            new OfficeLocationDto(), new ProfileEmail(),
            new ProfileEmail(), new ProfileEmail(),
            new ApplicationDto()
        ));
        meetings.add(new MeetingResponse(
            2L,
            new OfficeLocationDto(), new ProfileEmail(),
            new ProfileEmail(), new ProfileEmail(),
            new ApplicationDto()
        ));

        Mockito.when(meetingService.getMeetingByInterviewerId(Mockito.anyLong()))
            .thenReturn(new ResponseTemplate<>(200, "Success", meetings));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/meetings/interviewer/{id}", 123L))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.data", Matchers.hasSize(meetings.size())))
            .andExpect(MockMvcResultMatchers.jsonPath("$.message", Matchers.is("Success")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data[0].id", Matchers.is(1L)))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data[1].id", Matchers.is(2L)));
    }

    @Test
    void testGetAllMeetings() throws Exception{
    }

    @Test
    @WithMockUser
    void testGetMeetingQuestion() throws Exception{
        MeetingQuestionDto meetingQuestionDto = new MeetingQuestionDto();
        meetingQuestionDto.setQuestionID(1L);
        meetingQuestionDto.setNote("Note");
        meetingQuestionDto.setMark(5);

        Mockito.when(meetingService.addMeetingQuestion(Mockito.anyLong(), Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt()))
            .thenReturn(new ResponseTemplate<>(201, "Successfully added", meetingQuestionDto));

        ObjectMapper objectMapper = new ObjectMapper();
        String requestJson = objectMapper.writeValueAsString(meetingQuestionDto);
        mockMvc.perform(post("/api/v1/meetings/{meetingId}/questions", 1L))
            .contentType(MediaType.APPLICATION_JSON)
            .content(requestJson)
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.data.questionID").value(1L))
            .andExpect(jsonPath("$.data.note").value("Note"))
            .andExpect(jsonPath("$.data.mark").value(5));

    }

    @Test
    @WithMockUser
    void testGetQuestionByMeetingId() throws Exception {
        QuestionSheet questionSheet = new QuestionSheet();
        questionSheet.setMeetingId(1L);

        List<QuestionDto> questionDtos = new ArrayList<>();
        questionDtos.add(new QuestionDto(1L, "Question 1", "EASY", "TECHNICAL", LocalDate.now(), LocalDate.now()));
        questionDtos.add(new QuestionDto(2L, "Question 2", "EASY", "TECHNICAL", LocalDate.now(), LocalDate.now()));
        questionSheet.setQuestions(questionDtos);

        Mockito.when(questionService.getQuestionSheetForMeeting(Mockito.eq(questionSheet.getMeetingId())))
            .thenReturn(new ResponseTemplate<>(200,"Success", questionSheet));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/meetings/{meetingId}/questions", questionSheet.getMeetingId()))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.meetingId", Matchers.is(questionSheet.getMeetingId().intValue())))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions", Matchers.hasSize(2)))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions[0].id", Matchers.is(1)))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions[0].question", Matchers.is("Question 1")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions[0].difficulty", Matchers.is("EASY")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions[0].category", Matchers.is("TECHNICAL")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions[1].id", Matchers.is(2)))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions[1].question", Matchers.is("Question 2")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions[1].difficulty", Matchers.is("MODERATE")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data.questions[1].category", Matchers.is("BEHAVIORAL")));
    }
}