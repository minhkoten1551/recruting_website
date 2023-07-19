package com.internship.jobportal.dto.auth;

import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.validator.ValidEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.util.Set;
@Schema(
        description = "Required information to register a new account"
)
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    @Schema(
            description = "username must be alphanumeric and at least 2 characters long, and exclude whitespace"
    )
    @Pattern(regexp = "\\w{2,15}", message = "The username '${validatedValue}' must be alphanumeric and at least 2 characters long")
    private String username;

    @Schema(
            description = "first name must be alphanumeric and at least 2 characters and at most 15 characters long"
    )
    @Pattern(regexp = "([a-zA-Z]{2,15}\\s?)+", message = "The first name '${validatedValue}' must be alphabetic characters and between 2 and 15 characters long")
    private String firstName;

    @Schema(
            description = "last name must be alphanumeric and at least 2 characters and at most 15 characters long"
    )
    @Pattern(regexp = "([a-zA-Z]{2,15}\\s?)+", message = "The last name '${validatedValue}' must be alphabetic character and between 2 and 15 characters long")
    private String lastName;

    @Schema(
            description = "email field"
    )
    @NotBlank
    @Email(message = "'${validatedValue}' is not a legitimate email address")
    private String email;

    @Schema(
            description = "password must be contains at least one capital letter, and one digit and has minimum length of 8 characters"
    )
    @Pattern(regexp = "^(?=.*[A-Z]).{6,}$",
            message = " Password must be at least 8 characters, contain at least one digit one lowercase letter, one uppercase letter, and no whitespace. ")
    private String password;

    @Schema(
            description = "Gender is either 'MALE' or 'FEMALE'. Otherwise, the value is rejected"
    )
    @ValidEnum(enumClass = Gender.class,
            message="'${validatedValue}' is not a valid value (['MALE', 'FEMALE'])")
    @NotEmpty
    private String gender;

    @Schema(
            description = "Phone number supports only Vietnamese phone-number format"
    )
    @Pattern(regexp = "/(03|05|07|08|09|01[2|6|8|9])+([0-9]{8})\\b/",
            message = "${validatedValue} is not a valid Vietnamese phone-number")
    private String phoneNumber;
    @Schema(
            description = "Roles attached to the new account." +
                    "If the field is left null, the default role is CANDIDATE"
    )
    @Nullable
    private Set<SimpleRoleDto> roles = Set.of(new SimpleRoleDto("CANDIDATE"));
}
