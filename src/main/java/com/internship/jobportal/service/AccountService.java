package com.internship.jobportal.service;

import com.internship.jobportal.dto.MeetingTime;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.AccountDto;

import com.internship.jobportal.dto.profile.ProfileEmail;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.model.User;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.multipart.MultipartFile;

public interface AccountService {

	/**
	 * Get all accounts
	 *
	 * @param username username to search for
	 * @param role     role to search for
	 * @param pageable page format to follow in the response
	 * @return a list of ProfileDto
	 */
	PaginatedResponseTemplate<List<AccountDto>> getAccounts(String username, String role,
		Pageable pageable);

	/**
	 * Get all accounts of a certain type
	 *
	 * @param type     account type to retrieve
	 * @param pageable page format to follow in the response
	 * @return a list of ProfileDto
	 */
	List<ProfileEmail> getAccountsByType(final String type, Pageable pageable);

	/**
	 * Update profile of an authenticated user
	 *
	 * @param userDetails information of the current user
	 * @param fields      fields that is made changed
	 * @param avatarImage new avatar to update
	 * @return a list of ProfileDto
	 */
	ProfileDto editProfile(UserDetails userDetails, Map<String, Object> fields,
		MultipartFile avatarImage);

	/**
	 * Get a certain account with id
	 *
	 * @param id of the account to search for
	 * @return information related to the required account
	 * @throws ResourceNotFoundException
	 */
	AccountDto getAccount(Long id);

	/**
	 * Delete a certain account with id
	 *
	 * @param id of the account to search for
	 * @throws ResourceNotFoundException
	 */
	void deleteAccount(Long id);

    List<AccountDto> getAvailableInterviewer(MeetingTime meetingTime, Pageable pageable);

	boolean isInterviewerAvailable(Long id, MeetingTime meetingTime);
}
