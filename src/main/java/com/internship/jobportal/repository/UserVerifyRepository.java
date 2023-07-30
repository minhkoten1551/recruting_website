package com.internship.jobportal.repository;

import com.internship.jobportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserVerifyRepository extends JpaRepository<User, Long> {
    @Query("SELECT u FROM User u WHERE u.username =:username")
    User findByUsername(String username);
}
