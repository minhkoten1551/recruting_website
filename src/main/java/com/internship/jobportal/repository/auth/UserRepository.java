package com.internship.jobportal.repository.auth;

import com.internship.jobportal.model.User;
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
//    @Query("""
//        SELECT u FROM User u JOIN u.roles r WHERE r.name = :roleName
//    """)
    List<User> findByRolesName(String roleName, Pageable pageable);

	Page<User> findAll(Specification<User> specification, Pageable pageable);
//    List<User> findUsersByIdIn(Collection<Long> id);
//    Optional<User> findUserByIdAndRolesContaining(Long id, Set<Role> roles);
}
