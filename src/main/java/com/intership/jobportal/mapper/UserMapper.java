package com.intership.jobportal.mapper;

import com.intership.jobportal.dto.auth.RegisterRequest;
import com.intership.jobportal.model.User;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {
    User toUser(RegisterRequest request);
}
