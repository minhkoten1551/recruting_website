package com.internship.jobportal.repository.auth;

import com.internship.jobportal.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(@Param("email") String email);
    Optional<User> findByEmailOrUsername(@Param("email") String email, @Param("username") String username);
    Optional<User> findByUsername(@Param("username") String username);
    List<User> findAllByUsername(@Param("username") String username);
    List<User> findByRolesName(@Param("name") String roleName);
}
