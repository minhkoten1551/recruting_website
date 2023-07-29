package com.internship.jobportal.repository;

import com.internship.jobportal.model.meeting.MeetingQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeetingQuestionRepository extends JpaRepository<MeetingQuestion, Long> {

}
