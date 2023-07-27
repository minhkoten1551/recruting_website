package com.internship.jobportal.dto.auth;

import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.validator.ValidEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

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
            description = "Roles attached to the new account." +
                    "If the field is left null, the default role is CANDIDATE"
    )
    @Nullable
    private Set<String> roles = Set.of("candidate");
}
