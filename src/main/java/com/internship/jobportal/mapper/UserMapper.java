package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {
    User toUser(RegisterRequest request);
}
