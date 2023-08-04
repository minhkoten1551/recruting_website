package com.internship.jobportal.repository;

import com.internship.jobportal.model.meeting.MeetingQuestion;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeetingQuestionRepository extends JpaRepository<MeetingQuestion, Long> {
    List<MeetingQuestion> findAllByMeetingId(Long meetingId);
}

