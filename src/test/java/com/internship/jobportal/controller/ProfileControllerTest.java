package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.service.AccountService;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class ProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private AccountService accountService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void editProfile() throws Exception{
        // Mocked profile data
        ProfileDto profileDto = new ProfileDto();
        profileDto.setLastName("Doe");
        profileDto.setDob(LocalDate.of(1990, 1, 1));
        profileDto.setGender("MALE");
        profileDto.setPhoneNumber("0987654321");
        profileDto.setEmail("john.doe@example.com");

        // Convert profileDto to JSON
        String profileJson = objectMapper.writeValueAsString(profileDto);

        MockMultipartFile profilePart = new MockMultipartFile(
            "data",
            "data.json",
            MediaType.APPLICATION_JSON_VALUE,
            profileJson.getBytes()
        );

        // Mock the behavior of the accountService.editProfile() method
        ProfileDto savedProfile = new ProfileDto();
        savedProfile.setId(1L);
        savedProfile.setLastName("Doe");
        savedProfile.setDob(LocalDate.of(1990, 1, 1));
        savedProfile.setGender("MALE");
        savedProfile.setPhoneNumber("0987654321");
        savedProfile.setEmail("john.doe@example.com");
        savedProfile.setAvatarImageUrl("http://example.com/avatar.jpg");

        when(accountService.editProfile(any(UserDetails.class), any(ProfileDto.class), any(MockMultipartFile.class)))
            .thenReturn(savedProfile);

        // Perform the request and verify the response
        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/v1/profile")
                .file(profilePart)
                .file("avatar", "avatar.jpg".getBytes()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code", is(HttpStatus.OK.value())))
            .andExpect(jsonPath("$.data.id", is(savedProfile.getId().intValue())))
            .andExpect(jsonPath("$.data.lastName", is(savedProfile.getLastName())))
            .andExpect(jsonPath("$.data.dob", is(savedProfile.getDob().toString())))
            .andExpect(jsonPath("$.data.gender", is(savedProfile.getGender())))
            .andExpect(jsonPath("$.data.phoneNumber", is(savedProfile.getPhoneNumber())))
            .andExpect(jsonPath("$.data.email", is(savedProfile.getEmail())))
            .andExpect(jsonPath("$.data.avatarImageUrl", is(savedProfile.getAvatarImageUrl())))
            .andExpect(jsonPath("$.messages", contains("Updated Successfully")));

        // Verify the accountService.editProfile() method is called
        verify(accountService).editProfile(any(UserDetails.class), any(ProfileDto.class), any(MockMultipartFile.class));
    }
}