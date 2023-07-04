package com.intership.jobportal.repository;

import com.intership.jobportal.model.Meeting;
import com.intership.jobportal.model.UserMeeting;
import com.intership.jobportal.model.UserMeetingKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserMeetingRepository extends JpaRepository<UserMeeting, UserMeetingKey> {
    List<UserMeeting> findByMeetingStatus(int meetingStatus);
    List<UserMeeting> findByMeeting(Meeting meeting);
}
