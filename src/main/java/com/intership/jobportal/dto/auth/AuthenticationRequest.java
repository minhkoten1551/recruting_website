package com.intership.jobportal.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class AuthenticationRequest {
    @NotBlank
    @JsonProperty("username")
    private String emailOrUsername;

    @NotBlank
    private String password;
}
