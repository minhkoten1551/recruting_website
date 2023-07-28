package com.internship.jobportal.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.apache.tomcat.util.buf.UEncoder;
import org.springframework.security.core.context.SecurityContextHolder;

@Schema(
        description = "Required credentials for a login request"
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class AuthenticationRequest {
    @Schema(
            description = "user password",
            example = "SadBadAndNaughty2k2"
    )
    @NotBlank
    private String password;
    @Schema(
            description = "This field contains either email address or an username",
            example= "Depressed_Developer"
    )
    @NotBlank
    @JsonProperty("username")
    private String emailOrUsername;
}
