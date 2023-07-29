package com.internship.jobportal.repository;


import com.internship.jobportal.model.cv.Application;
import org.springframework.data.jpa.repository.JpaRepository;
<<<<<<< HEAD
<<<<<<< HEAD
import org.springframework.stereotype.Repository;

@Repository
=======

>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
public interface ApplicationRepository extends JpaRepository<Application, Long> {
//    @Query("SELECT a FROM Application a JOIN FETCH a.jobPost jp JOIN FETCH a.resume WHERE a.id = :applicationId")
//    public List<Application> getApplicationWithJobPostAndCVById(@Param("id") Long applicationId);
}
