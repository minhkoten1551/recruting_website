package com.internship.jobportal.service;


import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingQuestionResponse;
import com.internship.jobportal.dto.meeting.QuestionDto;
import com.internship.jobportal.dto.meeting.QuestionMeetingResponse;
import com.internship.jobportal.dto.meeting.QuestionRequest;
import com.internship.jobportal.dto.meeting.QuestionResponse;
import com.internship.jobportal.model.meeting.Question;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

public interface QuestionService {

    List<Question> getAllQuestions(int page);

    PaginatedResponseTemplate<List<QuestionDto>> getAllQuestions(int page, int size);

    ResponseTemplate<QuestionDto> getQuestionById(Long id);


    ResponseTemplate<QuestionResponse> createQuestion(QuestionRequest questionRequest);

    ResponseTemplate<QuestionResponse> updateQuestion(Long id, QuestionRequest updatedQuestion);

    boolean deleteQuestion(long id);
    public QuestionMeetingResponse getQuestionByMeetingId(@PathVariable Long meetingId);
}
