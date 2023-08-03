package com.internship.jobportal.controller;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.QuestionDto;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.repository.QuestionRepository;
import com.internship.jobportal.service.QuestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    @Autowired
    public QuestionController(QuestionRepository questionRepository,
        QuestionService questionService) {
        this.questionRepository = questionRepository;
        this.questionService = questionService;
    }

    @Operation(
        summary = "Find all the questions",
        description = "Use this endpoint for interviewer/recruiter/admin to get all existed questions."
    )
    @ApiResponse(
        responseCode = "201",
        description = "Successfully find all questions"
    )
    @GetMapping("")
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }


    @Operation(
        summary = "Find question by id",
        description = "Use this endpoint for interviewer/recruiter/admin to get a question by id."
    )
    @ApiResponse(
        responseCode = "201",
        description = "Successfully get question by id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
        Optional<Question> optionalQuestion = questionRepository.findById(id);
        return optionalQuestion.map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @Operation(
        summary = "Create questions",
        description = "Use this endpoint for interviewer/recruiter/admin to create new questions"
    )
    @ApiResponse(
        responseCode = "201",
        description = "Successfully create question"
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseTemplate<QuestionDto>> createQuestion(
        @RequestBody QuestionDto question) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(questionService.createQuestion(question));
    }


    @Operation(
        summary = "Update questions",
        description = "Use this endpoint for interviewer/recruiter/admin to update created questions"
    )
    @ApiResponse(
        responseCode = "201",
        description = "Successfully update question"
    )
    @PatchMapping("/{id}")
    public ResponseEntity<ResponseTemplate<QuestionDto>> updateQuestion(
        @PathVariable Long id,
        @RequestBody QuestionDto updatedQuestion
    ) {
        return ResponseEntity.ok(questionService.updateQuestion(id, updatedQuestion));
    }


    @Operation(
        summary = "Delete questions",
        description = "Use this endpoint for interviewer/recruiter/admin to delete existed questions"
    )
    @ApiResponse(
        responseCode = "201",
        description = "Successfully delete question"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteQuestion(@PathVariable Long id) {
        return ResponseEntity.ok().body(questionService.deleteQuestion(id));
    }
}
