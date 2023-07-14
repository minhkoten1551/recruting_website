package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.User.UserBuilder;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.contanst.Gender;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-07-14T20:09:30+0700",
    comments = "version: 1.4.1.Final, compiler: javac, environment: Java 20.0.1 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public User toUser(RegisterRequest request) {
        if ( request == null ) {
            return null;
        }

        UserBuilder user = User.builder();

        user.username( request.getUsername() );
        user.password( request.getPassword() );
        if ( request.getGender() != null ) {
            user.gender( Enum.valueOf( Gender.class, request.getGender() ) );
        }
        user.phoneNumber( request.getPhoneNumber() );
        user.email( request.getEmail() );
        user.firstName( request.getFirstName() );
        user.lastName( request.getLastName() );
        user.roles( roleDtoSetToRoleSet( request.getRoles() ) );

        return user.build();
    }

    protected Set<Role> roleDtoSetToRoleSet(Set<RoleDto> set) {
        if ( set == null ) {
            return null;
        }

        Set<Role> set1 = new HashSet<Role>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( RoleDto roleDto : set ) {
            set1.add( roleMapper.toRole( roleDto ) );
        }

        return set1;
    }
}
