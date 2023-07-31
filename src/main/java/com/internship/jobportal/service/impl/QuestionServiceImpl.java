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
        Optional<Question> optionalQuestion = questionRepository.findById(id);
        if (!optionalQuestion.isPresent()) {
            throw new ResourceNotFoundException("Question not found with id:%".formatted(id));
        }
        Question question = optionalQuestion.get();
        QuestionDto questionDto = questionMapper.toQuestionDto(question);
        return ResponseTemplate.<QuestionDto>builder()
            .code(HttpStatus.OK.value())
            .messages("Get question sucessfully")
            .data(questionDto)
            .build();
    }

    @Override
    public ResponseTemplate<QuestionResponse>createQuestion(
        QuestionRequest request ) {
        Question question = questionMapper.toQuestionEntity(request);
        question.setQuestion(request.getQuestion());
        question.setCategory(request.getCategory());
        question.setDifficulty(request.getDifficulty());
        question.setCreateDate(request.getCreateDate());
        question.setUpdateDate(request.getUpdateDate());

        Question savedQuestion = questionRepository.save(question);


        QuestionResponse questionResponse = questionMapper.questionToResponse(savedQuestion);

        return ResponseTemplate.<QuestionResponse>builder()
            .code(HttpStatus.CREATED.value())
            .messages("Create Question Successfully")
            .data(questionResponse)
            .build();
    }

    @Override
    public ResponseTemplate<QuestionResponse> updateQuestion(Long id, QuestionRequest request) {
        Question question = questionRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(String.format("Can not found id:%",id)));
        question.setCategory(request.getCategory());
        question.setDifficulty(request.getDifficulty());
        question.setUpdateDate(request.getUpdateDate());

        Question updateQuestion = questionRepository.save(question);
        return ResponseTemplate.<QuestionResponse>builder()
            .code(HttpStatus.OK.value())
            .messages("Update Question Successfully")
            .data(questionMapper.questionToResponse(updateQuestion))
            .build();
    }
    @Override
    public boolean deleteQuestion(long id){
    Question question = questionRepository.findById(id)
        .orElseThrow(()-> new ResourceNotFoundException("not found id:%" + id));
    questionRepository.delete(question);
    return true;
    }


    @Override
    public QuestionMeetingResponse getQuestionByMeetingId(Long meetingId){
        List<MeetingQuestion> meetingQuestions = meetingQuestionRepository.findAllByMeetingId(meetingId);
        List< ShortQuestionResponse> shortQuestionResponses = new ArrayList<>();
        for (MeetingQuestion mq:meetingQuestions){
            Question q = questionRepository.findById(mq.getQuestionId()).orElseThrow(()-> new ResourceNotFoundException("not found Questionid:%" + mq.getQuestionId()));
            shortQuestionResponses.add(new ShortQuestionResponse(q.getId(),q.getQuestion()));
        }
        return new QuestionMeetingResponse(meetingId,shortQuestionResponses);
    }
}
