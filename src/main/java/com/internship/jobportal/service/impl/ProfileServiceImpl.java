package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.model.Profile;
import com.internship.jobportal.repository.ProfileRepository;
import com.internship.jobportal.service.ProfileService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
    private final ProfileRepository profileRepository;
    private final ModelMapper modelMapper;

    @Override
    public ProfileDto getProfileById(Long id) {
        Profile profile = profileRepository.findById(id).orElse(null);
        return convertToDto(profile);
    }

    @Override
    public List<ProfileDto> getAllProfiles() {
        List<Profile> profiles = profileRepository.findAll();
        return profiles.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProfileDto createProfile(ProfileDto profileDto) {
        Profile profile = convertToEntity(profileDto);
        profile.setCreatedDate(LocalDateTime.now());
        profile.setUpdatedDate(LocalDateTime.now());
        Profile savedProfile = profileRepository.save(profile);
        return convertToDto(savedProfile);
    }

    @Override
    public ProfileDto updateProfile(Long id, ProfileDto profileDto) {
        Profile profileToUpdate = profileRepository.findById(id).orElse(null);
        if (profileToUpdate == null) {
            return null; // or throw an exception indicating profile not found
        }

        // Update the properties of the Profile entity with data from the ProfileDto
        profileToUpdate.setFirstName(profileDto.getFirstName());
        profileToUpdate.setLastName(profileDto.getLastName());
        profileToUpdate.setContactNumber(profileDto.getContactNumber());
        profileToUpdate.setUserImageURL(profileDto.getUserImageURL());
        profileToUpdate.setEnabled(profileDto.isEnabled());
        profileToUpdate.setStreet(profileDto.getStreet());
        profileToUpdate.setDistrict(profileDto.getDistrict());
        profileToUpdate.setCity(profileDto.getCity());
        profileToUpdate.setGender(profileDto.getGender());
        profileToUpdate.setUpdatedDate(LocalDateTime.now());

        Profile updatedProfile = profileRepository.save(profileToUpdate);
        return convertToDto(updatedProfile);
    }

    @Override
    public void deleteProfile(Long id) {
        profileRepository.deleteById(id);
    }

    private ProfileDto convertToDto(Profile profile) {
        return modelMapper.map(profile, ProfileDto.class);
    }

    private Profile convertToEntity(ProfileDto profileDto) {
        return modelMapper.map(profileDto, Profile.class);
    }
}
