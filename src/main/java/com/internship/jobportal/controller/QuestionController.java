package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.QuestionDto;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.repository.QuestionRepository;
import com.internship.jobportal.service.QuestionService;

import java.net.BindException;
import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.hibernate.validator.constraints.Range;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/questions")
public class QuestionController {
    private final QuestionService questionService;

    @GetMapping
    public ResponseEntity<PaginatedResponseTemplate<List<QuestionDto>>> getAllQuestions(
            @RequestParam(defaultValue = "1") @Range(min=1, max=100)Integer page,
            @RequestParam(defaultValue = "10") @Range(min=1, max=50) Integer size
    ) {
        PageRequest pageFormat = PageRequest.of(page-1, size);
        return ResponseEntity.ok(questionService.getAllQuestions(pageFormat));
    }
    @Operation(
            summary = "Find question by id",
            description = "Use this endpoint for interviewer/recruiter/admin to get a question by id."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully get question by id"
    )
    @GetMapping("/{id:[\\d]+}")
    public ResponseEntity<ResponseTemplate<QuestionDto>> getQuestionById(@PathVariable Long id) {
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }


    @PostMapping
    public ResponseEntity<ResponseTemplate<QuestionDto>> createQuestion(
        @Valid @RequestBody QuestionDto question
    ) {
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
    @PatchMapping("/{id:[\\d]+}")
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
    @DeleteMapping("/{id:[\\d]+}")
    public ResponseEntity<ResponseTemplate<String>> deleteQuestion(@PathVariable Long id) {
        return ResponseEntity.ok().body(questionService.deleteQuestion(id));
    }
}
