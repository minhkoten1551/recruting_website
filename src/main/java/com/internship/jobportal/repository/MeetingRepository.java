package com.internship.jobportal.repository;

import com.internship.jobportal.model.meeting.Meeting;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
<<<<<<< HEAD
<<<<<<< HEAD
=======
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import org.springframework.stereotype.Repository;

@Repository
=======

>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    @Query("SELECT m from Meeting m WHERE m.date = :date")
    public List<Meeting> getMeetingByDate(@Param("date") LocalDate date);

    @Query("SELECT m from Meeting m WHERE m.date = CURRENT_DATE AND m.interviewer.id = :userId")
    public List<Meeting> getDailyAgenda(@Param("userId") Long userId);

    @Query("SELECT m FROM Meeting m WHERE m.id = :id")
    public List<Meeting> getMeetingById(@Param("id") Long id);

    @Query("SELECT m FROM Meeting m WHERE m.candidate.email = :email")
    public List<Meeting> getMeetingByCandidateEmail(@Param("email") String email);

    @Query("SELECT m FROM Meeting m WHERE m.interviewer.id = :id")
    public List<Meeting> getMeetingByInterviewerId(@Param("id") Long id);
}
