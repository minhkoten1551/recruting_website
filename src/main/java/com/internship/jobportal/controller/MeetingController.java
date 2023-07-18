package com.internship.jobportal.controller;


import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.service.MeetingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Meeting endpoints",
        description = "REST API for create/update/get status meeting services"
)
@RestController
@RequestMapping("/api/v1/meetings")
@RequiredArgsConstructor
public class MeetingController {
    @Autowired
    private MeetingService meetingService;

    @Operation(
            summary = "Add meeting",
            description = "This endpoint is used for making a new meeting"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully create meeting"
    )
    @PostMapping
    public MeetingResponse createMeeting(@Valid @RequestBody MeetingRequest request){
        return meetingService.createMeeting(request);
    }

    @Operation(
            summary = "Get meeting",
            description = "This endpoint is used for getting a existing meeting"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully find meeting"
    )
    @GetMapping(path="/{id}")
    public MeetingResponse getMeetings(@PathVariable long id){
        return meetingService.find(id);
    }

    @Operation(
            summary = "Update Meeting",
            description = "This endpoint is used for updating existing meeting"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully edit meeting"
    )
    @PutMapping(path="/{id}/{status}")
    public MeetingResponse updateMeetings(@PathVariable Long id, @PathVariable final String status){
        return meetingService.update(id, status);
    }

    @Operation(
            summary = "Delete Meeting",
            description = "This endpoint is used for deleting meeting"
    )
    @ApiResponse(
            responseCode = "200",
            description = "SUccessfully delete meeting"
    )
    @DeleteMapping(path="{id}")
    public MeetingResponse deleteMeetings(@PathVariable long id){
        return meetingService.delete(id);
    }


}
