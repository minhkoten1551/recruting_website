package com.internship.jobportal.service.impl;

import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AccountService;
import lombok.RequiredArgsConstructor;

import java.util.List;
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final UserRepository userRepository;
    // TODO: add pagination and filter for this service
    @Override
    public List<User> getAccounts() {
        return userRepository.findAll();
    }
}
