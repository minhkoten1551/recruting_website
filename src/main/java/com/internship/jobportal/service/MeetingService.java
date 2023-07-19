package com.internship.jobportal.service;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.meeting.Status;
import org.springframework.stereotype.Service;

@Service
public interface MeetingService {
    MeetingResponse createMeeting(MeetingRequest request);

    MeetingResponse find(long id);

    MeetingResponse update(long id, String status);

    MeetingResponse delete(final Long id);

    Status findStatus(String status);

}

