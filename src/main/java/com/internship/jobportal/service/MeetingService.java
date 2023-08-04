package com.internship.jobportal.service;

import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.question.MeetingQuestionDto;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public interface MeetingService {

    /**
     * Create new meeting
     *
     * @param request information of meeting to be created
     * @return MeetingResponse  access MeetingResponse for new meeting
     * @throws IllegalArgumentException the status is an external status
     * @author Tuan Nghiep
     */
    ResponseTemplate<MeetingResponse> create(MeetingRequest request, UserDetails userDetails);

    ResponseTemplate<MeetingResponse> find(long id);

    ResponseTemplate<MeetingResponse> update(Long id, Map<String, Object> fields);

    boolean delete(final Long id);

    List<MeetingResponse> getMeetingByDate(LocalDate date);

    ResponseTemplate<List<MeetingResponse>> getMeetingByInterviewerId(Long id);

    List<MeetingResponse> getAllMeetings(UserDetails userDetails, Pageable pageable);

    ResponseTemplate<MeetingQuestionDto> addMeetingQuestion(Long meetingid,
                                                            Long questionId, String note, Integer mark);

}

