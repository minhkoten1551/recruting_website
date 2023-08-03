package com.internship.jobportal.service;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.profile.ProfileRequest;
import com.internship.jobportal.dto.profile.ProfileResponse;
import java.util.List;

public interface ProfileService {

    ResponseTemplate<ProfileResponse> getProfileById(Long id);

    List<ProfileResponse> getAllProfiles();

    ResponseTemplate<ProfileResponse> createProfile(ProfileRequest request);

    ResponseTemplate<ProfileResponse> updateProfile(Long id, ProfileRequest request);

    boolean deleteProfile(Long id);
}
