package com.internship.jobportal.repository;

import com.internship.jobportal.model.meeting.Meeting;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    @Query("SELECT m from Meeting m WHERE m.date = :date")
    List<Meeting> getMeetingByDate(@Param("date") LocalDate date);

    @Query("SELECT m from Meeting m WHERE m.date = CURRENT_DATE AND m.interviewer.id = :userId")
    List<Meeting> getDailyAgenda(@Param("userId") Long userId);

    @Query("SELECT m FROM Meeting m WHERE m.candidate.email = :email")
    List<Meeting> getMeetingByCandidateEmail(@Param("email") String email);

    @Query("SELECT m FROM Meeting m WHERE m.interviewer.id = :id")
    List<Meeting> getMeetingByInterviewerId(@Param("id") Long id);

    List<Meeting> findById(Long id, Pageable pageable);
    List<Meeting> findByInterviewerId(Long id, Pageable pageable);
}
