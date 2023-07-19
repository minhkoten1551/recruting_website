package com.intership.jobportal.service.impl;

import com.intership.jobportal.dto.ResponseTemplate;
import com.intership.jobportal.dto.meeting.MeetingRequest;
import com.intership.jobportal.dto.meeting.MeetingResponse;
import com.intership.jobportal.model.meeting.Meeting;
import com.intership.jobportal.model.meeting.Status;
import com.intership.jobportal.repository.MeetingRepository;
import com.intership.jobportal.repository.StatusRepository;
import com.intership.jobportal.service.MeetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MeetingServiceImpl implements MeetingService {
    private final MeetingRepository meetingRepository;
    private final StatusRepository statusRepository;

    /**
     * Create new meeting
     *
     * @param request information of meeting to be created
     * @return from     access MeetingResponse for new meeting
     * @throws IllegalArgumentException the status is an external status
     * @author Tuan Nghiep
     */

    public ResponseTemplate<MeetingResponse> createMeeting(MeetingRequest request) {
        Status status = findStatus(request.status);
        final Meeting meeting = new Meeting(
                request.date,
                request.startHour,
                request.endHour,
                request.candidateName,
                request.position,
                request.interviewerName,
                status
        );
        var create = from(meetingRepository.save(meeting));
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully created")
                .data(create)
                .build();
    }

    public ResponseTemplate<MeetingResponse> find(long id){
        var findMeeting = from(
                meetingRepository
                        .findById(id)
                        .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown id %s", id)))
        );
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully found")
                .data(findMeeting)
                .build();
    }

    public ResponseTemplate<MeetingResponse> update(long id, String status){
        Meeting foundMeeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown id %s", id)));
        foundMeeting.setStatus(findStatus(status));
        var updateMeeting = from(meetingRepository.save(foundMeeting));
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully updated")
                .data(updateMeeting)
                .build();
    }

    public ResponseTemplate<MeetingResponse> delete(final Long id) {
        final Meeting foundMeeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown id %s", id)));

        meetingRepository.delete(foundMeeting);

        var deleteMeeting = from(foundMeeting);
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully deleted")
                .data(deleteMeeting)
                .build();
    }

    public Status findStatus(String status) {
        return statusRepository
                .findOne(Example.of(new Status(status)))
                .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown status %s", status)));
    }

    private static MeetingResponse from(Meeting meeting){
        return new MeetingResponse(
                meeting.getId(),
                meeting.getDate(),
                meeting.getStartHour(),
                meeting.getEndHour(),
                meeting.getCandidateName(),
                meeting.getPosition(),
                meeting.getInterviewerName(),
                meeting.getStatus().getStatus()
        );
    }
}


