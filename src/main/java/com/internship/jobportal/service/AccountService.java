package com.internship.jobportal.service;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.AccountDto;

import com.internship.jobportal.dto.ResponseTemplate;
import java.util.List;
import java.util.Map;
import org.springframework.web.multipart.MultipartFile;

public interface AccountService {

    List<AccountDto> getAccounts();

     ProfileDto editProfile(String name, Map<String, Object> fields, MultipartFile avatarImage);

    AccountDto getAccount(Long id);

    void deleteAccount(Long id);

    ProfileDto getProfileByUsername(String username);
}
