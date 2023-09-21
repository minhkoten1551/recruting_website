package com.internship.jobportal.service;

import com.internship.jobportal.dto.profile.ProfileResponse;
import java.util.List;

public interface ProfileService {

    List<ProfileResponse> getAllProfiles();

    boolean deleteProfile(Long id);
}
