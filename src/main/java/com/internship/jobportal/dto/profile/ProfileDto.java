package com.internship.jobportal.dto.profile;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.candidate.CandidateSkillDto;
import com.internship.jobportal.dto.candidate.EducationDetailDto;
import com.internship.jobportal.dto.candidate.ExperienceDetailDto;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.validator.ValidEnum;
import com.internship.jobportal.view.ProfileView;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import javax.annotation.Nullable;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ProfileDto{
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @Schema(
            description = "first name must be alphanumeric and at least 2 characters and at most 15 characters long",
            example = "Thanh"
    )
    @Pattern(regexp = "([a-zA-ZÀ-ỹ]+\\s?)+", message = "The first name '${validatedValue}' must be Vietnamese alphabetic characters")
    private String firstName;

    @Schema(
            description = "last name must be alphanumeric and at least 2 characters and at most 15 characters long",
            example = "Le"
    )
    @Pattern(regexp = "([a-zA-ZÀ-ỹ]{2,15}\\s?)+", message = "The last name '${validatedValue}' must be alphabetic character and between 2 and 15 characters long")
    private String lastName;

    @Schema(
            description = "date of birth in format yyyy-mm-dd",
            example = "30-12-2002"
    )
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate dob;
    @Schema(
            description = "Gender is either 'MALE' or 'FEMALE'. Otherwise, the value is rejected",
            example = "MALE"
    )
    @ValidEnum(enumClass = Gender.class,
            message="'${validatedValue}' is not a valid value (['MALE', 'FEMALE', 'OTHER'])")
    @Nullable
    private String gender;
    @Schema(
            description = "Phone number supports only Vietnamese phone-number format",
            example = "0989809800"
    )
    @Nullable
    @Pattern(regexp = "(03|05|07|08|09|01[2|6|8|9])([0-9]{8})",
            message = "${validatedValue} is not a valid Vietnamese phone-number")
    private String phoneNumber;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String avatarImageUrl;

    @Email
//    @JsonView(ProfileView.ProfileEmail.class)
    private String email;

    private CandidateSkillDto candidateSkill;
    private EducationDetailDto educationDetail;
    private ExperienceDetailDto experienceDetail;
    private ResumeDto resume;
}
