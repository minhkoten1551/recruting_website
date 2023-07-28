package com.internship.jobportal.service;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface ProfileService {

    ResponseTemplate<ProfileDto> getProfileById(Long id);

    List<ProfileDto> getAllProfiles();

    ResponseTemplate<ProfileDto> createProfile(ProfileDto profileDto);

    ResponseTemplate<ProfileDto> updateProfile(Long id, ProfileDto profileDto);

    boolean deleteProfile(Long id);
}
