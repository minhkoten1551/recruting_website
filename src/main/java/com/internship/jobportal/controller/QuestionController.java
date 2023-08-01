package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingQuestionResponse;
import com.internship.jobportal.dto.meeting.QuestionDto;
import com.internship.jobportal.dto.meeting.QuestionMeetingResponse;
import com.internship.jobportal.model.meeting.MeetingQuestion;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.repository.MeetingQuestionRepository;
import com.internship.jobportal.repository.QuestionRepository;
import com.internship.jobportal.service.QuestionService;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/questions")
public class QuestionController {

    private final QuestionRepository questionRepository;

    private final QuestionService questionService;
    private final MeetingQuestionRepository meetingQuestionRepository;

    @Autowired
    public QuestionController(MeetingQuestionRepository meetingQuestionRepository,
        QuestionRepository questionRepository, QuestionService questionService) {
        this.meetingQuestionRepository = meetingQuestionRepository;
        this.questionRepository = questionRepository;
        this.questionService = questionService;
    }

    @GetMapping(" ")
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
        Optional<Question> optionalQuestion = questionRepository.findById(id);
        return optionalQuestion.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping("/create")
    public ResponseEntity<ResponseTemplate<QuestionDto>> createQuestion(@RequestBody QuestionDto question) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(questionService.createQuestion(question));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<ResponseTemplate<QuestionDto>> updateQuestion(
            @PathVariable Long id,
            @RequestBody QuestionDto updatedQuestion
    ) {
        return ResponseEntity.ok(questionService.updateQuestion(id, updatedQuestion));
    }


    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Boolean> deleteQuestion(@PathVariable Long id) {
        return ResponseEntity.ok().body(questionService.deleteQuestion(id));

    }
}
