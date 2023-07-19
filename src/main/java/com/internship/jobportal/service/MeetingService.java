package com.internship.jobportal.service;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.Status;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.StatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

public interface MeetingService {
    MeetingResponse createMeeting(MeetingRequest request);
    MeetingResponse find(long id);
    MeetingResponse update(long id, String status);
    MeetingResponse delete(final Long id);
    Status findStatus(String status);
}

