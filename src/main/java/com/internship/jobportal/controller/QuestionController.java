package com.internship.jobportal.controller;

import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.question.QuestionDto;
import com.internship.jobportal.service.QuestionService;

import java.util.List;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;
    @Operation(
            summary = "Get all questions stored in the system",
            description = "Used this instance to inspect all queestions"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved"
    )
    @GetMapping
    public ResponseEntity<PaginatedResponseTemplate<List<QuestionDto>>> getAllQuestions(
            @RequestParam(defaultValue = "1") @Range(min=1, max=100)Integer page,
            @RequestParam(defaultValue = "10") @Range(min=1, max=50) Integer size
    ) {
        PageRequest pageFormat = PageRequest.of(page-1, size);
        return ResponseEntity.ok(questionService.getAllQuestions(pageFormat));
    }
    @Operation(
            summary = "Get questions by Id",
            description = "Use this endpoint to get questions by its id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved"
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
            responseCode = "200",
            description = "Updated successfully"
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
            responseCode = "200",
            description = "Deleted Successfully"
    )
    @DeleteMapping("/{id:[\\d]+}")
    public ResponseEntity<ResponseTemplate<String>> deleteQuestion(@PathVariable Long id) {
        return ResponseEntity.ok().body(questionService.deleteQuestion(id));
    }
}
