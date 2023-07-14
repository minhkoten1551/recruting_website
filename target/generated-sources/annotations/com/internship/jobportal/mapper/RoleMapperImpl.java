package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.auth.Role.RoleBuilder;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-07-14T20:09:31+0700",
    comments = "version: 1.4.1.Final, compiler: javac, environment: Java 20.0.1 (Oracle Corporation)"
)
@Component
public class RoleMapperImpl implements RoleMapper {

    @Override
    public Role toRole(RoleDto roleDto) {
        if ( roleDto == null ) {
            return null;
        }

        RoleBuilder role = Role.builder();

        role.name( roleDto.getName() );

        return role.build();
    }
}
