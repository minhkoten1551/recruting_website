package com.internship.jobportal.repository;

import com.internship.jobportal.model.cv.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}
