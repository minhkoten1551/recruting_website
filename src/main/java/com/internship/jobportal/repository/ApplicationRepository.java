package com.internship.jobportal.repository;


import com.internship.jobportal.model.cv.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    @Query("SELECT a FROM Application a JOIN FETCH a.jobPost jp JOIN FETCH a.resume WHERE a.id = :applicationId")
    Application findApplicationWithJobPostAndCVById(Long applicationId);
}
