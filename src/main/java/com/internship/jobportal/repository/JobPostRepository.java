package com.internship.jobportal.repository;

<<<<<<< HEAD
import java.util.List;

import com.internship.jobportal.model.post.JobPost;
=======
import com.internship.jobportal.model.post.JobPost;
import java.time.LocalDate;
import java.util.List;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JobPostRepository extends JpaRepository<JobPost, Long> {
<<<<<<< HEAD
//    List<JobPost> findAll();

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.expectedSalary = :expectedSalary")
    public JobPost getPostBySalary(@Param("expectedSalary") Integer expectedSalary);

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.expectedSalary BETWEEN :minSalary AND :maxSalary")
    public List<JobPost> getPostBySalaryRange(@Param("minSalary") Integer minSalary,
                                        @Param("maxSalary") Integer maxSalary);
=======

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.expectedSalary = :expectedSalary")
    public List<JobPost> getPostBySalary(@Param("expectedSalary") Integer expectedSalary);

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.expectedSalary BETWEEN :minSalary AND :maxSalary")
    public List<JobPost> getPostBySalaryRange(
        @Param("minSalary") Integer minSalary,
        @Param("maxSalary") Integer maxSalary
    );

    @Query(value = "SELECT jp FROM JobPost jp JOIN jp.officeLocation ol WHERE ol.officeName ILIKE %:officeName%")
    public List<JobPost> getPostByLocationName(@Param("officeName") String officeName);

    @Query(value = "SELECT jp FROM JobPost jp WHERE jp.createdAt >= :createdAt")
    public List<JobPost> getPostByCreatedTime(@Param("createdAt") LocalDate createdAt);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
}
