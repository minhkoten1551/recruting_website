package com.internship.jobportal.repository;


import com.internship.jobportal.model.cv.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
//    @Query("SELECT a FROM Application a JOIN FETCH a.jobPost jp JOIN FETCH a.resume WHERE a.id = :applicationId")
//    public List<Application> getApplicationWithJobPostAndCVById(@Param("id") Long applicationId);

	public boolean existsApplicationByCandidateIdAndJobPostId(Long candidateId, Long jobPostId);
}
