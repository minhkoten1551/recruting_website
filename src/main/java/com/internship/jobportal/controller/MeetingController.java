package com.internship.jobportal.controller;


import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.meeting.*;
import com.internship.jobportal.dto.question.MeetingQuestionDto;
import com.internship.jobportal.dto.question.QuestionSheet;
import com.internship.jobportal.service.MeetingService;
import com.internship.jobportal.service.QuestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.awt.print.PageFormat;
import java.time.LocalDate;
import java.util.List;

@Tag(
        name = "Meeting API",
        description = "API serves meeting-related functionalities: create, find, update, delete meeting"
)
@RestController
@RequestMapping(value = "/api/v1/meetings")
@RequiredArgsConstructor
@Validated
public class MeetingController {
    private final QuestionService questionService;
    private final MeetingService meetingService;

    @Operation(
            summary = "Creating new meeting",
            description = "Recruiter user makes a request to this API to hold a new meeting"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully created"
    )
    @ApiResponse(
            responseCode = "400",
            description = """
                    - Date must not be null
                    - Date must be a future date
                    - StartHour must not be null
                    - EndHour must not be null
                    - CandidateName must not be blank
                    - Position must not be blank
                    - InterviewerName must not be blank
                    - Status is not either "Scheduled", "Completed" or "Canceled"
                    """
    )
    @PostMapping
    public ResponseEntity<ResponseTemplate<MeetingResponse>> createMeeting(
            @Valid @RequestBody MeetingRequest request,
            @AuthenticationPrincipal UserDetails userDetails
            ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meetingService.create(request, userDetails));
    }

    @Operation(
            summary = "Find meeting",
            description = "Use this endpoint to find an existing meeting"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully found"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Unknown id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<ResponseTemplate<MeetingResponse>> getMeetings(@PathVariable long id) {
        return ResponseEntity.ok(meetingService.find(id));
    }

    @Operation(
            summary = "Update meeting",
            description = "Use this endpoint to update an existing meeting"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully updated"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Unknown id"
    )
    @PutMapping("/{id}")
    public ResponseEntity<ResponseTemplate<MeetingResponse>> updateMeeting(
            @PathVariable Long id,
            @RequestBody MeetingRequest request
    ) {
        var meeting = meetingService.update(id, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meeting);
    }

    @Operation(
            summary = "Delete meeting",
            description = "Use this endpoint to delete an existing meeting"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully deleted"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Unknown id"
    )
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<String> cancelMeeting(@PathVariable long id) {
        boolean isDeleted = meetingService.delete(id);
        if (isDeleted) {
            String successMessage = "Meeting deleted successfully";
            return ResponseEntity.ok(successMessage);
        } else {
            String errorMessage = "Meeting could not be deleted with id: %s".formatted(id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
        }
    }

    @Operation(
            summary = "Find meeting by date",
            description = "Use this endpoint to find an existing meeting using date"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully found"
    )
    @ApiResponse(
            responseCode = "404",
            description = "There is no meeting scheduled for this date"
    )
    @GetMapping("/date")
    public ResponseEntity<List<MeetingResponse>> getMeetingByDate(@RequestParam(value = "date") String date) {
        LocalDate meetingDate = null;
        if (date != null) {
            meetingDate = LocalDate.parse(date);
        }
        List<MeetingResponse> meetingDtoList = meetingService.getMeetingByDate(meetingDate);
        return ResponseEntity.ok(meetingDtoList);
    }

    @Operation(
            summary = "Find all meetings assigned for an interviewer",
            description = "Use this endpoint for interviewer to find their assigned meetings"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully found"
    )
    @ApiResponse(
            responseCode = "404",
            description = "There is no meeting scheduled for this interviewer"
    )
    @GetMapping("/interviewer/{id}")
    public ResponseEntity<ResponseTemplate<List<MeetingResponse>>> getMeetingByInterviewerId(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(meetingService.getMeetingByInterviewerId(id));
    }

    @Operation(
            summary = "Find all meetings assigned for an user",
            description = "Use this endpoint for interviewer to find their assigned meetings"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully get all meetings"
    )
    @GetMapping
    @PreAuthorize("hasRole('INTERVIEWER')")
    public ResponseEntity<List<MeetingResponse>> getAllMeetings(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "1") @Range(min = 1, max = 10) int page,
            @RequestParam(defaultValue = "10") @Range(min = 1, max = 50) int size
    ) {
        PageRequest pageFormat = PageRequest.of(page, size);
        return ResponseEntity.ok(meetingService.getAllMeetings(userDetails, pageFormat));
    }

    @Operation(
            summary = "Add questions into a meeting",
            description = "Use this endpoint for interviewer to add questions into their assigned meetings"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully add question"
    )
    @PostMapping("/{meetingId}/questions")
    public ResponseEntity<ResponseTemplate<MeetingQuestionDto>> addQuestionToMeeting(
            @RequestBody MeetingQuestionDto req,
            @PathVariable("meetingId") Long meetingId
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meetingService.addMeetingQuestion(meetingId, req.getQuestionID(), req.getNote(), req.getMark()));
    }

    @Operation(
            summary = "Find all questions used in a meeting",
            description = "Use this endpoint for interviewer to find questions in meetings"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Successfully get questions"
    )
    @GetMapping("/{meetingId}/questions")
    public ResponseEntity<ResponseTemplate<QuestionSheet>> getQuestionByMeetingId(@PathVariable Long meetingId) {
        return ResponseEntity.ok(questionService.getQuestionSheetForMeeting(meetingId));
    }
}
