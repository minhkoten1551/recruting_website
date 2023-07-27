package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.UserMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDate;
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
    public List<AccountDto> getAccounts() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProfileDto editProfile(final String name, Map<String, Object> fields) {
        var savedProfile = userRepository.findByUsername(name)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with name: " + name));
        fields.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(User.class, key.toString());
            field.setAccessible(true);
            Class<?> type = field.getType();
            if (type.equals(LocalDate.class)) {
                value = LocalDate.parse((String)value);
            } else if (type.equals(Gender.class)) {
                value = Gender.valueOf((String)value);
            }
            ReflectionUtils.setField(field, savedProfile, value);
        });
        return userMapper.toProfileDto(userRepository.save(savedProfile));
    }

    @Override
    public AccountDto getAccount(Long id) {
        var savedUser = userRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User not found with id: " + id)
        );
        return userMapper.toUserDto(savedUser);
    }

    @Override
    public void deleteAccount(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Account not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

}
