package com.internship.jobportal.repository;

import com.internship.jobportal.model.post.JobPost;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository("jpaJobPostRepository")
public interface JobPostRepository extends JpaRepository<JobPost, Long> {

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.expectedSalary = :expectedSalary")
    public List<JobPost> getPostBySalary(@Param("expectedSalary") Integer expectedSalary);

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.expectedSalary BETWEEN :minSalary AND :maxSalary")
    public List<JobPost> getPostBySalaryRange(
            @Param("minSalary") Integer minSalary,
            @Param("maxSalary") Integer maxSalary
    );

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.expectedSalary >= :minSalary")
    public List<JobPost> getPostByMinSalary(@Param("minSalary") Integer minSalary);

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.expectedSalary <= :maxSalary")
    public List<JobPost> getPostByMaxSalary(@Param("maxSalary") Integer maxSalary);

    @Query(value = "SELECT jp FROM JobPost jp JOIN jp.officeLocation ol WHERE ol.officeName ILIKE %:officeName%")
    public List<JobPost> getPostByLocationName(@Param("officeName") String officeName);

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.createdDate >= :createdDate")
    public List<JobPost> getPostByCreatedTime(@Param("createdDate") LocalDateTime createdDate);

    Page<JobPost> findAll(Specification<JobPost> specification, Pageable pageable);
}
