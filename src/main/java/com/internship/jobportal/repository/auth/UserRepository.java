package com.internship.jobportal.repository.auth;

import com.internship.jobportal.model.User;
import jakarta.servlet.http.Cookie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(@Param("email") String email);
    Optional<User> findByEmailOrUsername(@Param("email") String email, @Param("username") String username);
    Optional<User> findByUsername(@Param("username") String username);
    List<User> findByRolesName(String roleName, Pageable pageable);
    Set<User> findByRolesName(String roleName);
    Page<User> findAll(Specification<User> specification, Pageable pageable);
    Set<User> findByRolesNameAndIdNotIn(String roleName, Collection<Long> id);
}
