package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.dto.auth.SimpleRoleDto;
import com.internship.jobportal.exception.InvalidRoleException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.repository.auth.RoleRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Mapper(componentModel = "spring", uses = {PermissionMapper.class, RoleRepository.class})
public abstract class RoleMapper {
    @Autowired
    private RoleRepository roleRepository;
    public abstract Role toRole(SimpleRoleDto simpleRoleDto);

    @Mapping(source = "name", target="roleName")
    @Mapping(source = "permissions", target="permissions", qualifiedByName = "toPermissionDtoList")
    public abstract RoleDto toRoleDto(Role role);

    @IterableMapping(elementTargetType = Role.class, qualifiedByName = "nameToRole")
    public abstract  Set<Role> roleNamesToRoles(Set<String> role);

    @IterableMapping(elementTargetType = String.class, qualifiedByName = "roleToName")
    public abstract  Set<String> rolesToNames(Set<Role> roles);

    @Named("toRoleDtoList")
    public List<RoleDto> toRoleDtoList(List<Role> roles){
        return roles.stream()
                .map(this::toRoleDto)
                .collect(Collectors.toList());
    }

    @Named("nameToRole")
    public Role nameToRole(String roleString) {
        return roleRepository.findByName(roleString.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Unknown role name: " + roleString));
    }

    @Named("roleToName")
    public String roleToName(Role role) {
        return role.getName();
    }
}
