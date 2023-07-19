package com.internship.jobportal.dto.auth;

import com.internship.jobportal.dto.PermissionDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class RoleDto {
    private Long id;
    private String roleName;
    private List<PermissionDto> permissions;
}
