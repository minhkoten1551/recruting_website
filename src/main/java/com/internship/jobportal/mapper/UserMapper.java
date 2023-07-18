package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {

    @Mapping(source ="username", target = "username")
    UserDto toUserDto(User user);
    User toUser(RegisterRequest request);
}
