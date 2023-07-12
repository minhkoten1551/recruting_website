package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.model.auth.Role;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface RoleMapper {
//    RoleMapper MAPPER = Mappers.getMapper(RoleMapper.class);
    Role toRole(RoleDto roleDto);
}
