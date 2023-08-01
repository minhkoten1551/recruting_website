package com.internship.jobportal.repository;


import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.cv.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long>,
	JpaSpecificationExecutor<Application> {
//    @Query("SELECT a FROM Application a JOIN FETCH a.jobPost jp JOIN FETCH a.resume WHERE a.id = :applicationId")
//    public List<Application> getApplicationWithJobPostAndCVById(@Param("id") Long applicationId);

	public Page<Application> findAllByCandidateId(Long candidateId,
		Pageable pageable);

	public List<Application> findAllByJobPostId(Long jobPostId);

	public boolean existsApplicationByCandidateIdAndJobPostId(Long candidateId, Long jobPostId);

	@Query("SELECT a FROM Application a WHERE a.resume.id =: id")
	public Application findByResumeId(Resume resumeId);
}
