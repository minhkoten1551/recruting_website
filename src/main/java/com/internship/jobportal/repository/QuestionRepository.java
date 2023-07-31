package com.internship.jobportal.repository;

import com.internship.jobportal.model.meeting.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {

}