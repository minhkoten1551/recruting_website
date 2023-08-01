package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.ProfileEmail;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.auth.RoleRepository;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.context.annotation.Primary;

@Primary
@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {
    @Mapping(source = "roles", target = "roles")
    AccountDto toUserDto(User user);

    User toUser(RegisterRequest request, @Context RoleRepository roleRepository);

    @Named("toProfileDto")
    ProfileDto toProfileDto(User savedUser);

    @Named("toProfileEmail")
    ProfileEmail toProfileEmail(User savedUser);
}
