package com.internship.jobportal.service;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.meeting.Status;
import com.internship.jobportal.dto.ResponseTemplate;
import org.springframework.stereotype.Service;

@Service
public interface MeetingService {

    /**
     * Create new meeting
     *
     * @param request           information of meeting to be created
     * @return MeetingResponse  access MeetingResponse for new meeting
     * @throws IllegalArgumentException the status is an external status
     * @author Tuan Nghiep
     */
    ResponseTemplate<MeetingResponse> createMeeting(MeetingRequest request);

    ResponseTemplate<MeetingResponse> find(long id);

    ResponseTemplate<MeetingResponse> update(long id, String status);

    ResponseTemplate<MeetingResponse> delete(final Long id);

    Status findStatus(String status);

}

