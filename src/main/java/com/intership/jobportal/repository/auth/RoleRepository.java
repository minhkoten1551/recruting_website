package com.intership.jobportal.repository.auth;

import com.intership.jobportal.model.auth.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

}
