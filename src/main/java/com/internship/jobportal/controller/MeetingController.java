package com.internship.jobportal.controller;


import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.service.MeetingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Meeting API",
        description = "API serves meeting-related functionalities: create, find, update, delete meeting"
)
@RestController
@RequestMapping(value = "/api/v1/meetings")
@RequiredArgsConstructor
public class MeetingController {
    private final MeetingService meetingService;

    @Operation(
            summary = "Creating new meeting",
            description = "Use this endpoint to create a new meeting"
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
    public ResponseEntity<ResponseTemplate<MeetingResponse>> createMeeting(@Valid @RequestBody MeetingRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meetingService.createMeeting(request));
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
            responseCode = "500",
            description = "Unknown id"
    )
    @GetMapping(path="/{id}")
    public ResponseEntity<ResponseTemplate<MeetingResponse>> getMeetings(@PathVariable long id){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meetingService.find(id));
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
            responseCode = "500",
            description = "Unknown id"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Unknown status, must be match with either Scheduled, Completed or Canceled"
    )
    @PutMapping(path="/{id}/{status}")
    public ResponseEntity<ResponseTemplate<MeetingResponse>> updateMeetings(@PathVariable Long id, @PathVariable final String status){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meetingService.update(id, status));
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
            responseCode = "500",
            description = "Unknown id"
    )
    @DeleteMapping(path="{id}")
    public ResponseEntity<ResponseTemplate<MeetingResponse>> deleteMeetings(@PathVariable long id){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meetingService.delete(id));
    }

}
