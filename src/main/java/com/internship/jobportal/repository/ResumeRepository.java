package com.internship.jobportal.repository;

import com.internship.jobportal.model.candidate.Resume;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    Page<Resume> findAllByCandidateProfileIdOrderByUpdatedDateDesc(Long candidateId,
        Pageable pageable);

    @Query("SELECT a FROM Application a WHERE a.resume.id =: id")
    public Resume findResumeId(Resume resumeId);
}
