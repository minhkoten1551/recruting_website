package com.internship.jobportal.service;

import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.mapper.RoleMapper;
import com.internship.jobportal.repository.auth.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public List<RoleDto> getSystemRoles() {
        var roles = roleRepository.findAll();
        return roleMapper.toRoleDtoList(roles);
    }


}
