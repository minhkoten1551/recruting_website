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

    @Query(value = "WITH latest_resumes AS " +
        "(SELECT *, ROW_NUMBER() OVER (PARTITION BY resume_name ORDER BY updated_date DESC) AS rn " +
        " FROM resume WHERE candidate_profile_id = :candidateId) " +
        "SELECT * FROM latest_resumes WHERE rn = 1", nativeQuery = true)
	Page<Resume> findLatestResumesByCandidateId(Long candidateId, Pageable pageable);

    @Query("SELECT a FROM Application a WHERE a.resume.id =: id")
    public Resume findResumeId(Resume resumeId);
}
