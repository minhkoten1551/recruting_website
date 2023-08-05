package com.internship.jobportal.dto;


import com.fasterxml.jackson.annotation.JsonView;
import com.internship.jobportal.view.View;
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
    @JsonView(View.Summary.class)
    private Long id;
    @Schema(
           example = "Depressed_Developer"
    )
    @JsonView(View.Summary.class)
    private String username;
    @Schema(
            example = "sadboy2k2@gmail.com"
    )
    @JsonView(View.Detail.class)
    private String email;
    @Schema(
            description = "Roles assigned to this account",
            example = "['ADMIN', 'RECRUITER']"
    )
    @JsonView(View.Detail.class)
    private Set<String> roles;
}
