package com.intership.jobportal.service;

import com.intership.jobportal.dto.ResponseTemplate;
import com.intership.jobportal.dto.meeting.MeetingRequest;
import com.intership.jobportal.dto.meeting.MeetingResponse;
import com.intership.jobportal.model.meeting.Status;
import org.springframework.stereotype.Service;

@Service
public interface MeetingService {
    ResponseTemplate<MeetingResponse> createMeeting(MeetingRequest request);

    MeetingResponse find(long id);

    MeetingResponse update(long id, String status);

    MeetingResponse delete(final Long id);

    Status findStatus(String status);

}

