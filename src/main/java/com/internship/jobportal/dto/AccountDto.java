package com.internship.jobportal.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDto {
    @Schema(
            description = "account id",
            example = "1"
    )
    private Long id;
    @Schema(
           example = "Depressed_Developer"
    )
    private String username;
    @Schema(
            example = "sadboy2k2@gmail.com"
    )
    private String email;
    @Schema(
            description = "Roles assigned to this account",
            example = "['ADMIN', 'RECRUITER']"
    )
    private Set<String> roles;
}
