package com.intership.jobportal.repository;

import com.intership.jobportal.model.CV;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CVRepository extends JpaRepository<CV, Long> {
    List<CV> findByCandidate_JobPost_IdAndId (Long jobPostId, Long cvId);
}
