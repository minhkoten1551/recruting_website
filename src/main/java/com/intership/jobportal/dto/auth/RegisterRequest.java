package com.intership.jobportal.dto.auth;

import com.intership.jobportal.model.contansts.Gender;
import com.intership.jobportal.validator.ValidEnum;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @Pattern(regexp = "\\w{2,15}", message = "The username '${validatedValue}' must be alphanumeric and at least 2 characters long")
    private String username;

    @Pattern(regexp = "([a-zA-Z]{2,15}\\s?)+", message = "The first name '${validatedValue}' must be alphabetic characters and between 2 and 15 characters long")
    private String firstName;

    @Pattern(regexp = "([a-zA-Z]{2,15}\\s?)+", message = "The last name '${validatedValue}' must be alphabetic character and between 2 and 15 characters long")
    private String lastName;

    @NotBlank
    @Email(message = "'${validatedValue}' is not a legitimate email address")
    private String email;

    @Pattern(regexp = "^(?=.*[A-Z]).{6,}$",
            message = " Password must be at least 8 characters, contain at least one digit one lowercase letter, one uppercase letter, one special character, and no whitespace. ")
    private String password;

    @ValidEnum(enumClass = Gender.class,
            message="'${validatedValue}' is not a valid value (['MALE', 'FEMALE'])")
    @NotEmpty
    private String gender;

    @Pattern(regexp = "/(03|05|07|08|09|01[2|6|8|9])+([0-9]{8})\\b/",
            message = "${validatedValue} is not a valid Vietnamese phone-number")
    private String phoneNumber;
    //  FIXME
//  consider the Register request from a user as Guest
//  and the Register request from an admin
    @NotEmpty
    private Set<RoleDto> roles;
}
