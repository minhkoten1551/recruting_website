package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.exception.FileFormatException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.ProfileMapper;
import com.internship.jobportal.model.candidate.Profile;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.repository.ProfileRepository;
import com.internship.jobportal.service.CloudinaryService;
import com.internship.jobportal.service.ProfileService;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Primary
@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    @Override
    public ResponseTemplate<ProfileDto> getProfileById(Long id) {
        Profile profile = profileRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)));
        ProfileDto profileToDto = profileMapper.toProfileDto(profile);
        return ResponseTemplate.<ProfileDto>builder()
            .code(HttpStatus.CREATED.value())
            .data(profileToDto)
            .build();
    }

    @Override
    public List<ProfileDto> getAllProfiles() {
        List<Profile> profiles = new ArrayList<>();
        profiles.addAll(profileRepository.findAll());
        return profileMapper.toProfileDtoList(profiles);
    }

    @Override
    public ResponseTemplate<ProfileDto> createProfile(ProfileDto profileDto) {
        Profile profile = profileMapper.toProfileEntity(profileDto);

        profile.setFirstName(profileDto.getFirstName());
        profile.setLastName(profileDto.getLastName());
        profile.setDob(profileDto.getDob());
        profile.setGender(Gender.valueOf(profileDto.getGender()));
        profile.setContactNumber(profileDto.getPhoneNumber());
        profile.setUserImageURL(profileDto.getAvatarImageUrl());

        Profile savedProfile = profileRepository.save(profile);

        ProfileDto profileToDto = profileMapper.toProfileDto(savedProfile);

        return ResponseTemplate.<ProfileDto>builder()
            .code(HttpStatus.CREATED.value())
            .messages("Profile created successfully")
            .data(profileToDto)
            .build();
    }

    @Override
    public ResponseTemplate<ProfileDto> updateProfile(Long id, ProfileDto profileDto) {
        Profile profile = profileRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)));

        if (profileDto.getFirstName() != null) {
            profile.setFirstName(profileDto.getFirstName());
        }
        if (profileDto.getLastName() != null) {
            profile.setLastName(profileDto.getLastName());
        }
        if (profileDto.getDob() != null) {
            profile.setDob(profileDto.getDob());
        }
        if (profileDto.getGender() != null) {
            profile.setGender(Gender.valueOf(profileDto.getGender()));
        }
        if (profileDto.getPhoneNumber() != null) {
            profile.setContactNumber(profile.getContactNumber());
        }
        if (profileDto.getAvatarImageUrl() != null) {
            profile.setUserImageURL(profile.getUserImageURL());
        }

        Profile updatedProfile = profileRepository.save(profile);

        return ResponseTemplate.<ProfileDto>builder()
            .code(HttpStatus.CREATED.value())
            .messages("Profile updated successfully")
            .data(profileMapper.toProfileDto(updatedProfile))
            .build();
    }

    @Override
    public boolean deleteProfile(Long id) {
        Profile profile = profileRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)));

        profileRepository.delete(profile);
        return true;
    }

}
