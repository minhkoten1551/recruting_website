package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.mapper.RoleMapper;
import com.internship.jobportal.repository.auth.RoleRepository;
import com.internship.jobportal.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Primary
@Service
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public List<RoleDto> getSystemRoles() {
        var roles = roleRepository.findAll();
        return roleMapper.toRoleDtoList(roles);
    }

    @Override
    public Boolean roleExists(String roleName) {
        return roleRepository.existsByName(roleName);
    }
}

