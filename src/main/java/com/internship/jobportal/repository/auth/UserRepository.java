package com.internship.jobportal.repository.auth;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(@Param("email") String email);
    Optional<User> findByEmailOrUsername(@Param("email") String email, @Param("username") String username);
    Optional<User> findByUsername(@Param("username") String username);
    List<User> findByRolesName(@Param("name") String roleName);
//    List<User> findUsersByIdIn(Collection<Long> id);
//    Optional<User> findUserByIdAndRolesContaining(Long id, Set<Role> roles);
}
