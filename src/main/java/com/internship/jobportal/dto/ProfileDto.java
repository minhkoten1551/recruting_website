package com.internship.jobportal.dto;

import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.validator.ValidEnum;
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
public class ProfileDto {
    @Schema(
            description = "first name must be alphanumeric and at least 2 characters and at most 15 characters long"
    )
    @Pattern(regexp = "([a-zA-Z]{2,15}\\s?)+", message = "The first name '${validatedValue}' must be alphabetic characters and between 2 and 15 characters long")
    private String firstName;

    @Schema(
            description = "last name must be alphanumeric and at least 2 characters and at most 15 characters long"
    )
    @Pattern(regexp = "([a-zA-Z]{2,15}\\s?)+", message = "The last name '${validatedValue}' must be alphabetic character and between 2 and 15 characters long")
    private String lastName;
    @Schema(
            description = "date of birth in format yyyy-mm-dd"
    )
    @DateTimeFormat
    private LocalDate dob;
    @Schema(
            description = "Gender is either 'MALE' or 'FEMALE'. Otherwise, the value is rejected"
    )
    @ValidEnum(enumClass = Gender.class,
            message="'${validatedValue}' is not a valid value (['MALE', 'FEMALE'])")
    @Nullable
    private String gender;
    @Schema(
            description = "Phone number supports only Vietnamese phone-number format"
    )
    @Nullable
    @Pattern(regexp = "(03|05|07|08|09|01[2|6|8|9])([0-9]{8})",
            message = "${validatedValue} is not a valid Vietnamese phone-number")
    private String phoneNumber;
    @Email
    private String email;
}
