package com.internship.jobportal.dto;

import com.internship.jobportal.model.contanst.Gender;

import java.time.LocalDate;

public class ProfileDto {
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Gender gender;
    private String email;
    private String phoneNumber;
}
