package com.internship.jobportal.repository.auth;

import com.internship.jobportal.model.auth.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

}
