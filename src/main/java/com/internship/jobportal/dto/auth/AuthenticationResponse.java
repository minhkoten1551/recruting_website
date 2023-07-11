package com.internship.jobportal.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
@Schema(
    description = "Login Response format"
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationResponse {
    @Schema(description = "Access token used to authenticate a client in subsequent requests")
    private String token;

    @Schema(description = "Refresh token used to request for a new access token once the current one expired")
    private String refreshToken;
}
