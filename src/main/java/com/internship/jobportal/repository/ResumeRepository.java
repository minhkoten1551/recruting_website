package com.internship.jobportal.repository;

import com.internship.jobportal.model.candidate.Resume;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

	@Query(value = """
		WITH latest_resumes AS
		(SELECT *, ROW_NUMBER() OVER (PARTITION BY resume_name ORDER BY updated_date DESC) AS rn
		FROM resume WHERE candidate_profile_id = ?1)
		SELECT * FROM latest_resumes WHERE rn = 1
		""", nativeQuery = true)
	Page<Resume> findLatestResumesByCandidateId(Long candidateId, Pageable pageable);

	Page<Resume> findAllByCandidateProfileIdAndDeletedFalse(Long candidateId,
		Pageable pageable);

	Page<Resume> findAllByCandidateProfileIdAndDeletedFalseAndResumeNameContainingIgnoreCase(
		Long candidateId, String resumeName, Pageable pageable);
}
