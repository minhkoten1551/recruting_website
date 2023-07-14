package com.internship.jobportal.mapper;

<<<<<<< HEAD
=======
import com.internship.jobportal.dto.UserDto;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {
<<<<<<< HEAD
=======

    UserDto toUserDto(User user);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
    User toUser(RegisterRequest request);
}
