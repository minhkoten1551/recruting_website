package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {
    @Mapping(source = "roles", target = "roles")
    AccountDto toUserDto(User user);
    User toUser(RegisterRequest request);

    ProfileDto toProfileDto(User savedUser);
}
