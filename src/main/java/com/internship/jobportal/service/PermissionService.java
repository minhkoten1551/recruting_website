package com.internship.jobportal.service;

import com.internship.jobportal.dto.auth.PermissionDto;

import java.util.List;

public interface PermissionService {
    List<PermissionDto> getSystemPermissions();

}
