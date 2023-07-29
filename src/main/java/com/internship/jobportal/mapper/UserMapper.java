package com.internship.jobportal.mapper;

<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.internship.jobportal.dto.UserDto;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.ProfileEmail;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.auth.RoleRepository;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.context.annotation.Primary;

@Primary
@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {
<<<<<<< HEAD
<<<<<<< HEAD
=======

    UserDto toUserDto(User user);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
    User toUser(RegisterRequest request);
=======
    @Mapping(source = "roles", target = "roles")
    AccountDto toUserDto(User user);

    User toUser(RegisterRequest request, @Context RoleRepository roleRepository);

    ProfileDto toProfileDto(User savedUser);

    ProfileEmail toProfileEmail(User savedUser);
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
}
