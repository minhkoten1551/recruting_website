package com.internship.jobportal.dto.auth;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.profile.ProfileEmail;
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
    @Schema(description = "account information")
    @JsonUnwrapped
    private AccountDto account;
    @JsonUnwrapped
    @Schema(description = "profile attached to the account")
    private ProfileDto profile;
    @Schema(description = "access token - used to identify the user")
    private String token;
    @Schema(description = "refresh token - used to request for a new access token")
    private String refreshToken;
}
