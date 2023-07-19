package com.internship.jobportal.dto.auth;

import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.model.contanst.Gender;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.Date;

@Schema(
    description = "Login Response format"
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationResponse {
    @Schema(description = "user information is included in this field")
    private UserDto user;
    @Schema(description = "Access token used to authenticate a client in subsequent requests")
    private String token;
    @Schema(description = "Refresh token used to request for a new access token once the current one expired")
    private String refreshToken;
}
