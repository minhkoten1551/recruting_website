package com.internship.jobportal.service;

import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.AccountDto;

import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Profile;
import org.springframework.web.multipart.MultipartFile;

public interface AccountService {

    List<AccountDto> getAccounts();
    List<ProfileDto> getAccounts(final String type);
    ProfileDto editProfile(String name, Map<String, Object> fields, MultipartFile avatarImage);

    AccountDto getAccount(Long id);

    ProfileDto getProfile(Long id);
    void deleteAccount(Long id);
}
