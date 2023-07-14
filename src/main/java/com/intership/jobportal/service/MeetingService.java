package com.intership.jobportal.service;

import com.intership.jobportal.dto.meeting.MeetingRequest;
import com.intership.jobportal.dto.meeting.MeetingResponse;
import com.intership.jobportal.model.meeting.Meeting;
import com.intership.jobportal.model.meeting.Status;
import com.intership.jobportal.repository.MeetingRepository;
import com.intership.jobportal.repository.StatusRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

@Service
public class MeetingService {

    @Autowired
    private MeetingRepository meetingRepository;

    @Autowired
    private StatusRepository statusRepository;

    public MeetingResponse createMeeting(MeetingRequest request) {
        final Meeting meeting = new Meeting(
                request.id,
                request.title,
                request.time,
                request.description,
                request.meetingStatus
        );
        return from(meetingRepository.save(meeting));
    }

    public MeetingResponse find(long id){
        return from(
                meetingRepository.findById(id).get()
        );
    }

    public MeetingResponse update(long id, String status){
        Meeting foundMeeting = meetingRepository
                .findById(id).get();
        foundMeeting.setMeetingStatus(findStatus(status));
        return from(meetingRepository.save(foundMeeting));
    }

    public Status findStatus(String status) {
        return statusRepository
                .findOne(Example.of(new Status(status)))
                .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown status %s", status)));
    }

    private static MeetingResponse from(Meeting meeting){
        return new MeetingResponse(
                meeting.getId(),
                meeting.getTitle(),
                meeting.getTime(),
                meeting.getDescription(),
                meeting.getMeetingStatus()
        );
    }
}

