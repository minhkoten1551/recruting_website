package com.internship.jobportal.repository;

import com.internship.jobportal.model.meeting.InterviewType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InterviewTypeRepository extends JpaRepository<InterviewType, Long> {

}
