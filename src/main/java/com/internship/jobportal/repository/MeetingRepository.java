package com.internship.jobportal.repository;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.meeting.Meeting;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MeetingRepository extends JpaRepository<Meeting, Long>{
    Set<Meeting> findByDate(@Param("date") LocalDate date);

    @Query("SELECT m FROM Meeting m WHERE m.candidate.email = :email")
    List<Meeting> getMeetingByCandidateEmail(@Param("email") String email);

    Set<Meeting> findMeetingByInterviewerId(@Param("id") Long id);
    Set<Meeting> findMeetingByCandidate(User candidate);
    Set<Meeting> findMeetingByInterviewer(User interviewer);
    Set<Meeting> findMeetingByRecruiter(User recruiter);
    @Query("""
        SELECT m.interviewer.id
        FROM Meeting m
        WHERE m NOT IN (SELECT meeting FROM Meeting meeting
            WHERE meeting.date = :date
            OR (meeting.startHour >= :endHour OR meeting.endHour <= :startHour)
            )
    """)
    Set<Long> findBusyInterviewer(
            @Param("date") LocalDate date,
            @Param("startHour") LocalTime startHour,
            @Param("endHour") LocalTime endHour
    );
}


