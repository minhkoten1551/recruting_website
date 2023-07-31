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
            description = "username must be alphanumeric and at least 2 characters long, and exclude whitespace",
            example = "Depressed_Developer"
    )
    @Pattern(regexp = "\\w{2,15}", message = "The username '${validatedValue}' must be alphanumeric and at least 2 characters long")
    private String username;

    @Schema(
            description = "email to register the account",
            example = "sadboy2k2@gmail.com"
    )
    @NotBlank
    @Email(message = "'${validatedValue}' is not a legitimate email address")
    private String email;

    @Schema(
            description = "password must be contains at least one capital letter, and one digit and has minimum length of 8 characters",
            example = "SadBadAndNaughty2k2"
    )
    @Pattern(regexp = "^(?=.*[A-Z]).{6,}$",
            message = " Password must be at least 8 characters, contain at least one digit one lowercase letter, one uppercase letter, and no whitespace. ")
    private String password;

    @Schema(
            description = """
                        Roles attached to the new account
                        - Default value: CANDIDATE
                        - Case insensitive: candidate and CandidatE are consider as the same
                        """,
            example = "candidate"
    )
    @Nullable
    private Set<String> roles = Set.of("candidate");
}
