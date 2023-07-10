package com.intership.jobportal.mapper;

import com.intership.jobportal.dto.auth.RoleDto;
import com.intership.jobportal.model.auth.Role;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface RoleMapper {
//    RoleMapper MAPPER = Mappers.getMapper(RoleMapper.class);
    Role toRole(RoleDto roleDto);
}
