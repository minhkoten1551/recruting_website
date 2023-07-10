package com.intership.jobportal.repository.auth;

import com.intership.jobportal.model.auth.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Long> {

}
