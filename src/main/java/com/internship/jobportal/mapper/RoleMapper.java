package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.dto.auth.SimpleRoleDto;
import com.internship.jobportal.model.auth.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;


@Mapper(componentModel = "spring", uses = PermissionMapper.class)
public interface RoleMapper {
    Role toRole(SimpleRoleDto simpleRoleDto);

    @Mapping(source = "name", target="roleName")
    @Mapping(source = "permissions", target="permissions", qualifiedByName = "toPermissionDtoList")
    RoleDto toRoleDto(Role role);

    @Named("toRoleDtoList")
    default List<RoleDto> toRoleDtoList(List<Role> roles){
        return roles.stream()
                .map(this::toRoleDto)
                .collect(Collectors.toList());
    }
}
