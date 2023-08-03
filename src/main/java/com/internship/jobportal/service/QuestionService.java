package com.internship.jobportal.service;


import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.QuestionDto;
import com.internship.jobportal.dto.meeting.QuestionMeetingResponse;
import org.springframework.data.domain.Pageable;

import java.net.BindException;
import java.util.List;

public interface QuestionService {

    PaginatedResponseTemplate<List<QuestionDto>> getAllQuestions(Pageable pageFormat);

    PaginatedResponseTemplate<List<QuestionDto>> getAllQuestions(int page, int size);

    ResponseTemplate<QuestionDto> getQuestionById(Long id);


    ResponseTemplate<QuestionDto> createQuestion(QuestionDto questionRequest) throws BindException;

    ResponseTemplate<QuestionDto> updateQuestion(Long id, QuestionDto updatedQuestion);

    ResponseTemplate<String> deleteQuestion(long id);

    QuestionMeetingResponse getQuestionSheetForMeeting(Long meetingId);
}
