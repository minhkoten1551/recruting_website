package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingQuestionResponse;
import com.internship.jobportal.dto.meeting.QuestionDto;
import com.internship.jobportal.dto.meeting.QuestionMeetingResponse;
import com.internship.jobportal.dto.meeting.QuestionRequest;
import com.internship.jobportal.dto.meeting.QuestionResponse;
import com.internship.jobportal.dto.meeting.ShortQuestionResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.QuestionMapper;
import com.internship.jobportal.model.meeting.MeetingQuestion;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.repository.MeetingQuestionRepository;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.QuestionRepository;
import com.internship.jobportal.service.QuestionService;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {
    private final MeetingQuestionRepository meetingQuestionRepository;

    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;
    private final MeetingRepository meetingRepository;


    @Override
    public List<Question> getAllQuestions(int page) {
        return questionRepository.findAll();
    }


    /**
     * @param page
     * @param size
     * @return
     */
    @Override
    public PaginatedResponseTemplate<List<QuestionDto>> getAllQuestions(int page, int size) {
        return null;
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
    public ResponseTemplate<QuestionDto> createQuestion(
        QuestionDto request) {
        Question question = questionMapper.toQuestion(request);
        questionRepository.save(question);
        return ResponseTemplate.<QuestionDto>builder()
            .code(HttpStatus.CREATED.value())
            .messages("Create Question Successfully")
            .data(request)
            .build();
    }

    @Override
    public ResponseTemplate<QuestionDto> updateQuestion(Long id, QuestionDto request) {
        Question question = questionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(String.format("Question cannot found id: " + id)));
        question.setCategory(request.getCategory());
        question.setDifficulty(request.getDifficulty());
        question.setUpdateDate(request.getUpdateDate());

        Question updateQuestion = questionRepository.save(question);
        return ResponseTemplate.<QuestionDto>builder()
            .code(HttpStatus.OK.value())
            .messages("Update Question Successfully")
            .data(questionMapper.toQuestionDto(updateQuestion))
            .build();
    }

    @Override
    public boolean deleteQuestion(long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("not found id:%" + id));
        questionRepository.delete(question);
        return true;
    }


    @Override
    public QuestionMeetingResponse getQuestionByMeetingId(Long meetingId) {
        List<MeetingQuestion> meetingQuestions = meetingQuestionRepository.findAllByMeetingId(meetingId);
        List<ShortQuestionResponse> shortQuestionResponses = new ArrayList<>();
        for (MeetingQuestion mq : meetingQuestions) {
            Question q = questionRepository.findById(mq.getQuestionId()).orElseThrow(() -> new ResourceNotFoundException("not found Questionid:%" + mq.getQuestionId()));
            shortQuestionResponses.add(new ShortQuestionResponse(q.getId(), q.getQuestion(),mq.getNote(),mq.getMark()));
        }
        return new QuestionMeetingResponse(meetingId, shortQuestionResponses);
    }
}
