package com.internship.jobportal.service;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.AccountDto;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.web.multipart.MultipartFile;

public interface AccountService {

    /**
     * Get all accounts in the system
     * Admin feature
     *
     * @param pageable page format to follow in the response
     * @return a list of AccountDto
     */
    PaginatedResponseTemplate<List<AccountDto>> getAccounts(String username, String role, Pageable pageable);
    List<ProfileDto> getAccountsByType(final String type, Pageable pageable);
    ProfileDto editProfile(String name, Map<String, Object> fields, MultipartFile avatarImage);

    AccountDto getAccount(Long id);

    ProfileDto getProfile(Long id);
    void deleteAccount(Long id);
}
