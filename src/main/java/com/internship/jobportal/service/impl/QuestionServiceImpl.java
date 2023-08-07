package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.question.MeetingQuestionDto;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.question.QuestionDto;
import com.internship.jobportal.dto.question.QuestionSheet;
import com.internship.jobportal.exception.ExistingException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.QuestionMapper;
import com.internship.jobportal.model.contanst.Category;
import com.internship.jobportal.model.contanst.Difficulty;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.repository.MeetingQuestionRepository;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.QuestionRepository;
import com.internship.jobportal.service.QuestionService;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {
    private final MeetingQuestionRepository meetingQuestionRepository;
    private final QuestionRepository questionRepository;
    private final MeetingRepository meetingRepository;
    private final QuestionMapper questionMapper;

    @Override
    public PaginatedResponseTemplate<List<QuestionDto>> getAllQuestions(Pageable pageable) {
        var questions = questionRepository.findAll(pageable);
        var questionDtos = questions.stream().map(questionMapper::toQuestionDto).toList();
        return PaginatedResponseTemplate.<List<QuestionDto>>builder()
                .code(HttpStatus.OK.value())
                .message("Get questions successfully")
                .data(questionDtos)
                .pageNumber(pageable.getPageNumber() + 1)
                .pageSize(pageable.getPageSize())
                .totalElements(questions.getTotalElements())
                .totalPages(questions.getTotalPages())
                .build();
    }

    @Override
    public ResponseTemplate<QuestionDto> getQuestionById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));
        QuestionDto questionDto = questionMapper.toQuestionDto(question);
        return ResponseTemplate.<QuestionDto>builder()
                .code(HttpStatus.OK.value())
                .messages("Get question successfully")
                .data(questionDto)
                .build();
    }

    @Override
    public ResponseTemplate<QuestionDto> createQuestion (QuestionDto request){
        Question question = questionMapper.toQuestion(request);
        try{
            var savedQuestion = questionRepository.save(question);
            return ResponseTemplate.<QuestionDto>builder()
                    .code(HttpStatus.CREATED.value())
                    .messages("Create Question Successfully")
                    .data(questionMapper.toQuestionDto(savedQuestion))
                    .build();
        }
        catch(DataIntegrityViolationException exception){
            throw new ExistingException("Question with existing content already exists");
        }
    }

    @Override
    public ResponseTemplate<QuestionDto> updateQuestion(Long id, QuestionDto request) {
        Question question = questionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(String.format("Question cannot found id: " + id)));

        question.setCategory(Category.valueOf(request.getCategory()));
        question.setDifficulty(Difficulty.valueOf(request.getDifficulty()));
        question.setUpdateDate(request.getUpdateDate());
        question.setQuestion(request.getQuestion());

        Question updateQuestion = questionRepository.save(question);

        return ResponseTemplate.<QuestionDto>builder()
            .code(HttpStatus.OK.value())
            .messages("Update Question Successfully")
            .data(questionMapper.toQuestionDto(updateQuestion))
            .build();
    }

    @Override
    public ResponseTemplate<String> deleteQuestion(long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found id: " + id));
        questionRepository.delete(question);
        return ResponseTemplate.<String>builder()
                .code(HttpStatus.OK.value())
                .messages("Deleted Successfully")
                .build();
    }


    @Override
    public ResponseTemplate<QuestionSheet> getQuestionSheetForMeeting(Long id) {
        if(!meetingRepository.existsById(id)){
            throw new ResourceNotFoundException("Meeting not found with id=" + id);
        }
        List<MeetingQuestionDto> questions = meetingQuestionRepository.findAllByMeetingId(id)
                .stream()
                .map(questionMapper::toMeetingQuestion)
                .toList();
        return ResponseTemplate.<QuestionSheet>builder()
                .data(new QuestionSheet(id, questions))
                .code(HttpStatus.OK.value())
                .messages("Successfully")
                .build();
    }
}
