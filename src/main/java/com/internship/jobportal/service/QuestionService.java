package com.internship.jobportal.service;


import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.QuestionDto;
import com.internship.jobportal.dto.meeting.QuestionMeetingResponse;
import com.internship.jobportal.model.meeting.Question;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface QuestionService {

    List<Question> getAllQuestions(int page);

    PaginatedResponseTemplate<List<QuestionDto>> getAllQuestions(int page, int size);

    ResponseTemplate<QuestionDto> getQuestionById(Long id);


    ResponseTemplate<QuestionDto> createQuestion(QuestionDto questionRequest);

    ResponseTemplate<QuestionDto> updateQuestion(Long id, QuestionDto updatedQuestion);

    boolean deleteQuestion(long id);

    public QuestionMeetingResponse getQuestionByMeetingId(@PathVariable Long meetingId);
}
