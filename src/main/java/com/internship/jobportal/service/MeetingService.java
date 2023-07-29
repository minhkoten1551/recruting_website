package com.internship.jobportal.service;

import com.internship.jobportal.dto.meeting.MeetingQuestionResponse;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.model.meeting.Meeting;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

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

    ResponseTemplate<MeetingResponse> updateMeeting(Long id, MeetingRequest request);

    boolean delete(final Long id);

    List<MeetingResponse> getMeetingByDate(LocalDate date);

    ResponseTemplate<List<MeetingResponse>> getMeetingByInterviewerId(Long id);

    List<MeetingResponse> getAllMeetings();

    ResponseTemplate<MeetingQuestionResponse> addMeetingQuestion(Long meetingid ,
        Long questionId, String note,int mark);

}

