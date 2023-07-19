package com.intership.jobportal.controller;


import com.intership.jobportal.dto.ResponseTemplate;
import com.intership.jobportal.dto.meeting.MeetingRequest;
import com.intership.jobportal.dto.meeting.MeetingResponse;
import com.intership.jobportal.service.MeetingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/meetings")
public class MeetingController {

    @Autowired
    private MeetingService meetingService;

    @PostMapping
    public ResponseEntity<ResponseTemplate> createMeeting(@Valid @RequestBody MeetingRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meetingService.createMeeting(request));
    }

    @GetMapping(path="/{id}")
    public MeetingResponse getMeetings(@PathVariable long id){
        return meetingService.find(id);
    }

    @PutMapping(path="/{id}/{status}")
    public MeetingResponse updateMeetings(@PathVariable Long id, @PathVariable final String status){
        return meetingService.update(id, status);
    }

    @DeleteMapping(path="{id}")
    public MeetingResponse deleteMeetings(@PathVariable long id){
        return meetingService.delete(id);
    }

}
