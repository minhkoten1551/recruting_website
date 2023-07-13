package com.internship.jobportal.repository;

import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.UserMeeting;
import com.internship.jobportal.model.meeting.UserMeetingKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserMeetingRepository extends JpaRepository<UserMeeting, UserMeetingKey> {
    List<UserMeeting> findByMeetingStatus(int meetingStatus);
    List<UserMeeting> findByMeeting(Meeting meeting);
}
