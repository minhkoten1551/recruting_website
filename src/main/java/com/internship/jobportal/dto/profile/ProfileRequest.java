package com.internship.jobportal.dto.profile;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.internship.jobportal.dto.candidate.CandidateSkillDto;
import com.internship.jobportal.dto.candidate.EducationDetailDto;
import com.internship.jobportal.dto.candidate.ExperienceDetailDto;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.validator.ValidEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import java.io.Serializable;
import java.time.LocalDate;
import javax.annotation.Nullable;

public class ProfileRequest implements Serializable {

    private String firstName;

    private String lastName;


    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate dob;

    @ValidEnum(enumClass = Gender.class,
        message="'${validatedValue}' is not a valid value (['MALE', 'FEMALE', 'OTHER'])")
    @Nullable
    private String gender;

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
