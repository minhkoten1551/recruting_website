package com.internship.jobportal.repository;


import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.cv.Application;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long>,
	JpaSpecificationExecutor<Application> {

	Page<Application> findAllByCandidateId(Long candidateId,
		Pageable pageable);

	List<Application> findAllByJobPostId(Long jobPostId);

	boolean existsApplicationByCandidateIdAndJobPostId(Long candidateId, Long jobPostId);


	List<Application> findAllByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

	List<Application> findAllByCreatedAtIsAfter(LocalDateTime date);


	int countByCreatedAtBetweenAndStatus(LocalDateTime startDate, LocalDateTime endDate, ApplicationStatus status);
}


