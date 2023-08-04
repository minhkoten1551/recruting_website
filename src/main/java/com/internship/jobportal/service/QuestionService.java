package com.internship.jobportal.service;


import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.question.QuestionDto;
import com.internship.jobportal.dto.question.QuestionSheet;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface QuestionService {

    PaginatedResponseTemplate<List<QuestionDto>> getAllQuestions(Pageable pageFormat);

    ResponseTemplate<QuestionDto> getQuestionById(Long id);

    ResponseTemplate<QuestionDto> createQuestion(QuestionDto questionRequest);

    ResponseTemplate<QuestionDto> updateQuestion(Long id, QuestionDto updatedQuestion);

    ResponseTemplate<String> deleteQuestion(long id);

    ResponseTemplate<QuestionSheet> getQuestionSheetForMeeting(Long meetingId);
}
