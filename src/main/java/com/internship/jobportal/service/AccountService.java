package com.internship.jobportal.service;

import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.UserDto;

import java.util.List;
import java.util.Map;

public interface AccountService {

    List<UserDto> getAccounts();

    ProfileDto editProfile(Long id, Map<Object, Object> fields);

    UserDto getAccount(Long id);
}
