package com.internship.jobportal.repository.auth;

import com.internship.jobportal.model.auth.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Long> {

}
