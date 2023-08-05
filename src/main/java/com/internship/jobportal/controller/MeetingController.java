package com.internship.jobportal.controller;


import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.meeting.*;
import com.internship.jobportal.dto.question.MeetingQuestionDto;
import com.internship.jobportal.dto.question.QuestionSheet;
import com.internship.jobportal.service.MeetingService;
import com.internship.jobportal.service.QuestionService;
import com.internship.jobportal.utils.DtoUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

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
    private final DtoUtil dtoUtil;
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
            - Date must be a future date
            - User with id is not a candidate
            - User with id is not an interviewer
            - Type is not either "OFFLINE", "ONLINE"
            - Status is not either "SCHEDULED", "ON_MEETING", "COMPLETED" or "CANCELED"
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
            responseCode = "200",
            description = "Successfully found"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Unknown id"
    )
    @GetMapping("/{id:[\\d]+}")
    public ResponseEntity<ResponseTemplate<MeetingResponse>> getMeetings(@PathVariable long id){
        return ResponseEntity.ok(meetingService.find(id));
    }

    @Operation(
            summary = "Update meeting",
            description = "Use this endpoint to update an existing meeting"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully updated"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Unknown meeting id"
    )
    @RequestMapping(value = "/{id:[\\d]+}", method = RequestMethod.PATCH,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseTemplate<MeetingResponse>> updateMeeting(
            @PathVariable Long id,
            @RequestBody MeetingRequest request
    ) {
        var meeting = meetingService.update(id, dtoUtil.filterNullValue(request));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meeting);
    }

    @Operation(
            summary = "Delete meeting",
            description = "Use this endpoint to delete an existing meeting"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully deleted"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Unknown meeting id"
    )
    @DeleteMapping(path = "/{id:[\\d]+}")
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
            responseCode = "200",
            description = "Successfully found"
    )
    @GetMapping("/date")
    public ResponseEntity<Set<MeetingResponse>> getMeetingByDate(@RequestParam(value = "date") String date) {
        LocalDate meetingDate = null;
        if (date != null) {
            meetingDate = LocalDate.parse(date);
        }
        Set<MeetingResponse> meetingDtoList = meetingService.getMeetingByDate(meetingDate);
        return ResponseEntity.ok(meetingDtoList);
    }

    @Operation(
            summary = "Find all meetings assigned for an interviewer by explicitly specifying his/her id",
            description = "Admin or recruiter will request to this endpoints for inspecting planned meeting for an interviewer account"
    )
    @ApiResponse(
            responseCode = "200",
            description = """
                    1. Successfully found
                    2. Empty list if no meeting arranged
                    """
    )
    @ApiResponse(
            responseCode = "404",
            description = "There is no existing interviewer account with the given id"
    )
    @GetMapping("/interviewer/{id}")
    public ResponseEntity<ResponseTemplate<Set<MeetingResponse>>> getMeetingsByInterviewerId(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(meetingService.getMeetingByInterviewerId(id));
    }

    @Operation(
            summary = "Find all meetings related to an account",
            description = """
                    - Use this endpoint for interviewer to find their assigned meetings
                    - The resulting data is meetings assigned to an account type. Therefore, it depends on the role
                    of the account made request
                    - The response is paginated with default value of page = 1, page size = 10
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = """
                    1. Interviewer account makes the request -> meetings assigned to the interviewer
                    2. Recruiter account makes the request -> meetings created by the recruiter
                    3. Candidate account makes the request -> meetings they will attend for interview
                    """
    )
    @GetMapping
    public ResponseEntity<ResponseTemplate<Set<MeetingResponse>>> getRelatedMeetings(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "1") @Range(min = 1, max = 10) int page,
            @RequestParam(defaultValue = "10") @Range(min = 1, max = 50) int size
    ) {
        PageRequest pageFormat = PageRequest.of(page, size);
        return ResponseEntity.ok(meetingService.getRelatedMeetings(userDetails, pageFormat));
    }

//    @Operation(
//            summary = "Add questions into a meeting",
//            description = "Use this endpoint to add questions into their assigned meetings"
//    )
//    @ApiResponse(
//            responseCode = "201",
//            description = "Successfully add question"
//    )
//    @PostMapping("/{meetingId:[\\d]+}/questions")
//    public ResponseEntity<ResponseTemplate<String>> addQuestionToMeeting(
//            @RequestBody QuestionSheet questionSheet,
//            @PathVariable("meetingId") Long meetingId
//    ) {
//        questionSheet.setMeetingId(meetingId);
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(meetingService.addQuestionSheetToMeeting(questionSheet));
//    }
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
            summary = "Get questionsheet prepared for a meeting",
            description = "Use this endpoint for interviewer to find questions he/she prepared"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Retrieved Successfully"
    )
    @GetMapping("/{meetingId:[\\d]+}/questions")
    public ResponseEntity<ResponseTemplate<QuestionSheet>> getQuestionByMeeting(@PathVariable Long meetingId) {
        return ResponseEntity.ok(questionService.getQuestionSheetForMeeting(meetingId));
    }
}
