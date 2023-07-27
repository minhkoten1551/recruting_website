package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.UserMapper;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // TODO: add pagination and filter for this service
    @Override
    public List<UserDto> getAccounts() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserDto)
                .collect(Collectors.toList());
    }

    @Override
        public ProfileDto editProfile(Long id, Map<Object, Object> fields) {
            var savedProfile = userRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Profile not found with id: " + id));
            fields.forEach((key, value) -> {
                Field field = ReflectionUtils.findField(ProfileDto.class, (String) key);
                field.setAccessible(true);
                ReflectionUtils.setField(field, savedProfile, value);
            });
            return userMapper.toProfileDto(userRepository.save(savedProfile));
    }

    @Override
    public UserDto getAccount(Long id) {
        var savedUser = userRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User not found with id: " + id)
        );
        return userMapper.toUserDto(savedUser);
    }

}
