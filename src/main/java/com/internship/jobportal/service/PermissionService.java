package com.internship.jobportal.service;

import com.internship.jobportal.dto.PermissionDto;
import com.internship.jobportal.mapper.PermissionMapper;
import com.internship.jobportal.model.auth.Permission;
import com.internship.jobportal.repository.auth.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class PermissionService {
    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    public List<PermissionDto> getSystemPermissions() {
        List<Permission> permissions = permissionRepository.findAll();
        return permissionMapper.toPermissionDtoList(permissions);
    }
}
