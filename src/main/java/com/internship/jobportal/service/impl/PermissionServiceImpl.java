package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.auth.PermissionDto;
import com.internship.jobportal.mapper.PermissionMapper;
import com.internship.jobportal.model.auth.Permission;
import com.internship.jobportal.repository.auth.PermissionRepository;
import com.internship.jobportal.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Primary
@Service
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    @Override
    public List<PermissionDto> getSystemPermissions() {
        List<Permission> permissions = permissionRepository.findAll();
        return permissionMapper.toPermissionDtoList(permissions);
    }
}
