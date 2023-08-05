package com.internship.jobportal.repository;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.meeting.Meeting;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import com.internship.jobportal.model.meeting.view.MeetingView;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    Set<Meeting> findByDate(@Param("date") LocalDate date);

    @Query("SELECT m FROM Meeting m WHERE m.candidate.email = :email")
    List<Meeting> getMeetingByCandidateEmail(@Param("email") String email);

//    @Query("SELECT m FROM Meeting m WHERE m.interviewer.id = :id")
    Set<Meeting> findMeetingByInterviewerId(@Param("id") Long id);
    Set<Meeting> findMeetingByCandidate(User candidate);
    Set<Meeting> findMeetingByInterviewer(User interviewer);
    Set<Meeting> findMeetingByRecruiter(User recruiter);

    List<Meeting> findByInterviewerId(Long id, Pageable pageable);
    Set<MeetingView> findDistinctByDateAndStartHourGreaterThanEqualAndEndHourLessThanEqual(LocalDate date, LocalTime startHour, LocalTime endHour);
}


