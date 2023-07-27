package com.internship.jobportal.dto;

import com.internship.jobportal.model.auth.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Schema(
        description = "Brief information to an account"
)
@Getter
@Setter
public class AccountDto {
    private String username;
    private String fullName;
    private String email;
    private List<Role> roles;
}
