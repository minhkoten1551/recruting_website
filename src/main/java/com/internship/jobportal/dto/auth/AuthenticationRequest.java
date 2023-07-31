package com.internship.jobportal.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Schema(
        description = "Required credentials for a login request"
)
@Getter
@Setter
@NoArgsConstructor
@JsonPropertyOrder({"username", "password"})
public class AuthenticationRequest {
    @Schema(
            description = "This field contains either email address or an username",
            example= "Depressed_Developer"
    )
    @NotBlank(message = "username must not be blank")
    @JsonProperty("username")
    private String emailOrUsername;
    @Schema(
            description = "user password",
            example = "SadBadAndNaughty2k2"
    )
    @NotBlank(message = "password must not be blank")
    private String password;
}
