package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.mapper.UserMapper;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Primary
@Service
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
}
