package com.internship.jobportal.service;

import com.internship.jobportal.dto.PermissionDto;
import com.internship.jobportal.mapper.PermissionMapper;
import com.internship.jobportal.model.auth.Permission;
import com.internship.jobportal.repository.auth.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface PermissionService {
    List<PermissionDto> getSystemPermissions();
}
