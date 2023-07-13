package com.internship.jobportal.controller;


import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.UserMeeting;
import com.internship.jobportal.model.meeting.UserMeetingKey;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.UserMeetingRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.MeetingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Tag(
        name = "Meeting endpoints",
        description = "REST API for create/update/get status meeting services"
)
@RestController
@RequestMapping("/api/v1/meetings")
@RequiredArgsConstructor
public class MeetingController {
    private final MeetingRepository meetingRepository;

    private final UserMeetingRepository userMeetingRepository;

    private final MeetingService meetingService;

    @Operation(
            summary = "Add meeting",
            description = "This endpoint is used for making a new meeting"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Bad request"
    )
    @PostMapping(path = "/")
    private ResponseEntity<Meeting> addMeeting(@RequestBody Meeting meeting){
        Meeting newlyAddedMeeting = meetingRepository.save(meeting);
        meetingService.saveNewUserMeeting(meeting, newlyAddedMeeting);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{uri}").buildAndExpand(newlyAddedMeeting.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @Operation(
            summary = "Get meeting",
            description = "This endpoint is used for getting a existing meeting"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    @GetMapping(path="/{id}")
    public Meeting getMeetings(@PathVariable long id){
        return meetingRepository.findById(id).get();
    }

    @Operation(
            summary = "User Pending Meeting",
            description = "This endpoint is used for user pending meeting"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    @GetMapping(path = "/{username}/pending")
    public List<Meeting> getPendingMeetings(@PathVariable String username){
        return meetingService.getMeetings(username, UserMeeting.STATUS_INVITED);
    }

    @Operation(
            summary = "User Accept Meeting",
            description = "This endpoint is used for user accepted meeting"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    @GetMapping(path = "/{username}/accepted")
    public List<Meeting> getAcceptedMeetings(@PathVariable String username){
        return meetingService.getMeetings(username, UserMeeting.STATUS_ACCEPTED);
    }

    @Operation(
            summary = "Meeting Update",
            description = "This endpoint is used for updating meeting status"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    @PutMapping(path = "/{username}/meetings/change-status")
    public ResponseEntity<UserMeeting> updateMeeting(@PathVariable String username,
             @RequestBody UserMeeting userMeeting) {

        UserMeetingKey key = userMeeting.getId();
        UserMeeting toUpdate = userMeetingRepository.findById(key).get();
        toUpdate.setMeetingStatus(userMeeting.getMeetingStatus());
        UserMeeting updatedUserMeeting = userMeetingRepository.save(toUpdate);

        return new ResponseEntity<>(updatedUserMeeting, HttpStatus.OK);
    }

    @Operation(
            summary = "Get user accepted",
            description = "This endpoint is used for get user accepted"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    @GetMapping(path = "/{meetingid}/stats/users/accept")
    public List<String> getUsernamesOfUsersWhoAccepted(@PathVariable long meetingid ){
        return meetingService.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_ACCEPTED );
    }

    @Operation(
            summary = "Get user declined",
            description = "This endpoint is used for get user declined"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    @GetMapping(path = "/{meetingid}/stats/users/decline")
    public List<String> getUsernamesOfUsersWhoDeclined(@PathVariable long meetingid ){
        return meetingService.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_REJECTED );
    }

    @Operation(
            summary = "Get user invited",
            description = "This endpoint is used for get user invited"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    @GetMapping(path = "/{meetingid}/stats/users/pend")
    public List<String> getUsernamesOfUsersWhoPended(@PathVariable long meetingid ){
        return meetingService.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_INVITED );
    }

}
