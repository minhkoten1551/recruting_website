package com.internship.jobportal.service;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.UserMeeting;
import com.internship.jobportal.model.meeting.UserMeetingKey;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.UserMeetingRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public interface MeetingService {
    List<Meeting> getMeetings(String aUsername, int aMeetingStatus);
    void saveNewUserMeeting(Meeting meetingRaw, Meeting meetingInDatabase);
    List<String> getUsernamesForGivenMeetingStatus(long meetingId, int meetingStatus);
}
