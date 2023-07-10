package com.intership.jobportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data

public class UserDto {
    @NotBlank(message = "Enter you email")
    @NotBlank(message = "Enter your first name")
    @NotBlank(message = "Enter your last name")
    @Pattern(regexp = "[a-zA-z]+", message = "name is not allowed to contain non-alphabetic characters")
    @Email(message = "Enter your valid Email address")
    private String email;
    private static String password;
    private String reenterpassword;
    private String lastname;
    private String firstname;
    private boolean accountVerified;
    public UserDto() {
    }

    public String getReenterpassword() {
        return reenterpassword;
    }

    public void setReenterpassword(String reenterpassword) {
        this.reenterpassword = reenterpassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public static String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public boolean isAccountVerified() {
        return accountVerified;
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", reenterpassword'" + reenterpassword + '\'' +
                ", lastname='" + lastname + '\'' +
                ", firstname='" + firstname + '\'' +
                '}';
    }
}
