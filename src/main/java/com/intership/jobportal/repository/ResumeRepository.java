package com.intership.jobportal.repository;

import com.intership.jobportal.model.candidate.Resume;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {

    @Query("SELECT r FROM Resume r WHERE r.candidateProfileId = ?1 ORDER BY r.uploadDate DESC")
    List<Resume> findByCandidateId(Long id);
}
