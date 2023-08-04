package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.profile.ProfileEmail;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.auth.RoleRepository;
import com.internship.jobportal.service.CloudinaryService;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;

@Primary
@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public abstract class UserMapper {
    @Autowired
    private CloudinaryService cloudinaryService;
    @Mapping(source = "roles", target = "roles")
    public abstract AccountDto toUserDto(User user);

    public abstract User toUser(RegisterRequest request, @Context RoleRepository roleRepository);

    @Named("toProfileDto")
    @Mapping(source="avatarImagePath", target="avatarImageUrl", qualifiedByName = "mapToImgUrl")
    public abstract ProfileDto toProfileDto(User savedUser);

    @Named("toProfileEmail")
    @Mapping(source="avatarImagePath", target="avatarImageUrl", qualifiedByName = "mapToImgUrl")
    public abstract ProfileEmail toProfileEmail(User savedUser);

    @Named("mapToImgUrl")
    public String mapToImgUrl(String path) {
        return cloudinaryService.getTransformedImageUrl(path, 200, 200);
    }
}