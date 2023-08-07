package com.internship.jobportal.service;

import com.internship.jobportal.dto.question.MeetingQuestionDto;
import com.internship.jobportal.dto.question.QuestionSheet;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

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

    Set<MeetingResponse> getMeetingByDate(LocalDate date);

    ResponseTemplate<Set<MeetingResponse>> getMeetingByInterviewerId(Long id);

    /**
     * Get meetings that the user planned to attend
     * <p>
     * Meetings he/she involves as an interviewer (who exams), a candidate (who is examined), a recruiter (who plan the meeting)
     *
     * @param userDetails information of the user to what role he/she plays
     * @param pageable    page format to return the result
     * @return paginated list of meetings
     */
    ResponseTemplate<Set<MeetingResponse>> getRelatedMeetings(UserDetails userDetails, Pageable pageable);


    ResponseTemplate<String> addQuestionSheetToMeeting(QuestionSheet questionSheet);

    ResponseTemplate<MeetingQuestionDto> addMeetingQuestion(Long meetingId, Long questionId,
                                                            String note, Integer mark);
}

