package com.internship.jobportal.controller;


import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.UserMeeting;
import com.internship.jobportal.model.meeting.UserMeetingKey;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.UserMeetingRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.MeetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/meetings")
@RequiredArgsConstructor
public class MeetingController {
    private final MeetingRepository meetingRepository;

    private final UserRepository userRepository;

    private final UserMeetingRepository userMeetingRepository;

    private final MeetingService meetingService;

    @PostMapping(path = "/")
    private ResponseEntity<Meeting> addMeeting(@RequestBody Meeting meeting){
        Meeting newlyAddedMeeting = meetingRepository.save(meeting);
        meetingService.saveNewUserMeeting(meeting, newlyAddedMeeting);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{uri}").buildAndExpand(newlyAddedMeeting.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @GetMapping(path="/{id}")
    public Meeting getMeetings(@PathVariable long id){
        return meetingRepository.findById(id).get();
    }


    @GetMapping(path = "/{username}/pending")
    public List<Meeting> getPendingMeetings(@PathVariable String username){
        return meetingService.getMeetings(username, UserMeeting.STATUS_INVITED);
    }

    @GetMapping(path = "/{username}/accepted")
    public List<Meeting> getAcceptedMeetings(@PathVariable String username){
        return meetingService.getMeetings(username, UserMeeting.STATUS_ACCEPTED);
    }

    @PutMapping(path = "/{username}/meetings/change-status")
    public ResponseEntity<UserMeeting> updateMeeting(@PathVariable String username,
            /*
             * @PathVariable long id,
             */ @RequestBody UserMeeting userMeeting) {

        UserMeetingKey key = userMeeting.getId();
        UserMeeting toUpdate = userMeetingRepository.findById(key).get();
        toUpdate.setMeetingStatus(userMeeting.getMeetingStatus());
        UserMeeting updatedUserMeeting = userMeetingRepository.save(toUpdate);

        return new ResponseEntity<>(updatedUserMeeting, HttpStatus.OK);
    }


    @GetMapping(path = "/{meetingid}/stats/users/accept")
    public List<String> getUsernamesOfUsersWhoAccepted(@PathVariable long meetingid ){
        return meetingService.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_ACCEPTED );
    }

    @GetMapping(path = "/{meetingid}/stats/users/decline")
    public List<String> getUsernamesOfUsersWhoDeclined(@PathVariable long meetingid ){
        return meetingService.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_REJECTED );
    }

    @GetMapping(path = "/{meetingid}/stats/users/pend")
    public List<String> getUsernamesOfUsersWhoPended(@PathVariable long meetingid ){
        return meetingService.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_INVITED );
    }

}
