package com.internship.jobportal.service;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.Status;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.StatusRepository;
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
        Status status = findStatus(request.status);
        final Meeting meeting = new Meeting(
                request.title,
                request.assignedFullName,
                request.candidateName,
                request.time,
                request.description,
                status
        );
        return from(meetingRepository.save(meeting));
    }

    public MeetingResponse find(long id){
        return from(
                meetingRepository
                        .findById(id)
                        .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown id %s", id)))
        );
    }

    public MeetingResponse update(long id, String status){
        Meeting foundMeeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown id %s", id)));
        foundMeeting.setStatus(findStatus(status));
        return from(meetingRepository.save(foundMeeting));
    }

    public MeetingResponse delete(final Long id) {
        final Meeting foundMeeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown id %s", id)));

        meetingRepository.delete(foundMeeting);

        return from(foundMeeting);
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
                meeting.getAssignedFullName(),
                meeting.getCandidateName(),
                meeting.getTime(),
                meeting.getDescription(),
                meeting.getStatus().getStatus()
        );
    }
}

