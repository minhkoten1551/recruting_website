package com.internship.jobportal.dto.auth;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.internship.jobportal.dto.AccountDto;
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
    @JsonInclude(Include.NON_NULL)
    @Schema(description = "user information is included in this field")
    private AccountDto user;
    @Schema(description = "Access token used to authenticate a client in subsequent requests")
    private String token;
    @Schema(description = "Refresh token used to request for a new access token once the current one expired")
    private String refreshToken;
}
