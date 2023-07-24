package com.internship.jobportal.service;

import com.internship.jobportal.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface AccountService {

    List<UserDto> getAccounts();
}
