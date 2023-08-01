package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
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
    private final MeetingQuestionRepository meetingQuestionRepository;

    private final QuestionRepository questionRepository;

    private final QuestionService questionService;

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

//    @GetMapping("/{meetingId}/questions")
//    public ResponseEntity<QuestionMeetingResponse> getQuestionByMeetingId(@PathVariable Long meetingId){
//        return ResponseEntity.ok(questionService.getQuestionByMeetingId(meetingId));
//    }


    @PostMapping("create")
    public Question createQuestion(@RequestBody Question question) {
        return questionRepository.save(question);
    }


    @PatchMapping("/{id}/update")
    public ResponseEntity<Question> updateQuestion(@PathVariable Long id, @RequestBody Question updatedQuestion) {
        Optional<Question> optionalQuestion = questionRepository.findById(id);
        if (optionalQuestion.isPresent()) {
            Question question = optionalQuestion.get();
            question.setQuestion(updatedQuestion.getQuestion());
            question.setCategory(updatedQuestion.getCategory());
            question.setDifficulty(updatedQuestion.getDifficulty());
            question.setUpdateDate(LocalDate.now());

            Question savedQuestion = questionRepository.save(question);
            return ResponseEntity.ok(savedQuestion);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Boolean> deleteQuestion(@PathVariable Long id) {
        return ResponseEntity.ok().body(questionService.deleteQuestion(id));

    }
}
