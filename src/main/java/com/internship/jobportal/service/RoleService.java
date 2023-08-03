package com.internship.jobportal.service;

import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.mapper.RoleMapper;
import com.internship.jobportal.repository.auth.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

public interface RoleService {
    List<RoleDto> getSystemRoles();
    Boolean roleExists(String roleName);
}
