package com.internship.jobportal.dto.profile;

import com.internship.jobportal.dto.profile.ProfileDto;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Profile includes also email of profile owner
 */
@Getter
@Setter
@NoArgsConstructor
public class ProfileEmail extends ProfileDto {
    @Email
    private String email;
    private String username;
}
