package com.internship.jobportal.dto;


import com.internship.jobportal.model.contanst.Gender;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto{
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private Date dob;
    private Gender gender;
    private String email;
    private String phoneNumber;
    private Set<String> roles;

}
