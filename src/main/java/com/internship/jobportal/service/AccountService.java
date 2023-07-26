package com.internship.jobportal.service;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.AccountDto;

import java.util.List;
import java.util.Map;

public interface AccountService {

    List<AccountDto> getAccounts();

    public ProfileDto editProfile(String name, Map<String, Object> fields);

    AccountDto getAccount(Long id);

    void deleteAccount(Long id);
}
