package com.internship.jobportal.service;

import com.internship.jobportal.dto.ProfileDto;
import java.util.List;

public interface ProfileService {

    ProfileDto getProfileById(Long id);

    List<ProfileDto> getAllProfiles();

    ProfileDto createProfile(ProfileDto profileDto);

    ProfileDto updateProfile(Long id, ProfileDto profileDto);

    void deleteProfile(Long id);
}
