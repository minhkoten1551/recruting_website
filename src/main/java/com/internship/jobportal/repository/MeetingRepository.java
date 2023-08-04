package com.internship.jobportal.repository;

import com.internship.jobportal.model.meeting.Meeting;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    @Query("SELECT m from Meeting m WHERE m.date = :date")
    public List<Meeting> getMeetingByDate(@Param("date") LocalDate date);

    @Query("SELECT m from Meeting m WHERE m.date = CURRENT_DATE AND m.interviewer.id = :userId")
    public List<Meeting> getDailyAgenda(@Param("userId") Long userId);

//    @Query("SELECT m FROM Meeting m WHERE m.id = :id")
//    public List<Meeting> getMeetingById(@Param("id") Long id);

    @Query("SELECT m FROM Meeting m WHERE m.candidate.email = :email")
    public List<Meeting> getMeetingByCandidateEmail(@Param("email") String email);

    @Query("SELECT m FROM Meeting m WHERE m.interviewer.id = :id")
    public List<Meeting> getMeetingByInterviewerId(@Param("id") Long id);

    boolean existsInterviewerIdAndStartHour(Long id, LocalTime startHour);

    boolean existsCandidateIdAndStartHour(Long id, LocalTime startHour);
}
