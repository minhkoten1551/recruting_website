package com.internship.jobportal.repository;


import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.cv.Application;

import java.time.LocalDateTime;

import com.internship.jobportal.model.cv.view.ApplicationView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long>,
	JpaSpecificationExecutor<Application> {

	Page<Application> findAllByCandidateId(Long candidateId,
		Pageable pageable);

	ApplicationView findOwnerById(Long id);
	boolean existsApplicationByCandidateIdAndJobPostId(Long candidateId, Long jobPostId);

	List<Application> findAllByCreatedAtIsAfter(LocalDateTime date);


	int countByCreatedAtBetweenAndStatus(LocalDateTime startDate, LocalDateTime endDate, ApplicationStatus status);

}


