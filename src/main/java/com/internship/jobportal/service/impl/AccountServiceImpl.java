package com.internship.jobportal.service.impl;

import static com.internship.jobportal.utils.FileFormatValidator.isSupportedImageFormat;
import static com.internship.jobportal.utils.UniqueFileNameGenerator.getFileExtension;

import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.MeetingTime;
import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.profile.ProfileEmail;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.exception.FileFormatException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.UserMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.view.MeetingView;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.CloudinaryService;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.internship.jobportal.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.elasticsearch.index.engine.Engine;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

	private final static String AVATAR_FOLDER = "avatar/";
	private final UserRepository userRepository;
	private final CloudinaryService cloudinaryService;
	private final UserMapper userMapper;
	private final RoleService roleService;
	private final MeetingRepository meetingRepository;

	@Override
	public PaginatedResponseTemplate<List<AccountDto>> getAccounts(String username, String role,
		Pageable pageable) {
		Specification<User> specification = Specification.where(null);
		if (username != null && !username.isBlank()) {
			specification = specification.and((root, query, criteriaBuilder) ->
				criteriaBuilder.like(criteriaBuilder.lower(root.get("username")),
					"%%%s%%".formatted(username)));
		}
		if (role != null && !role.isBlank()) {
			specification = specification.and((root, query, criteriaBuilder) ->
				criteriaBuilder.equal(root.join("roles").get("name"), role.toUpperCase()));
		}

		Page<User> userPage = userRepository.findAll(specification, pageable);

		List<AccountDto> accountDtoList = userPage.stream()
			.map(userMapper::toUserDto)
			.collect(Collectors.toList());

		return PaginatedResponseTemplate.<List<AccountDto>>builder()
			.code(HttpStatus.OK.value())
			.message("Get accounts successfully")
			.pageNumber(pageable.getPageNumber() + 1)
			.pageSize(pageable.getPageSize())
			.totalPages(userPage.getTotalPages())
			.totalElements(userPage.getTotalElements())
			.data(accountDtoList)
			.build();
	}
	@Override
	public List<ProfileEmail> getAccountsByType(final String type, Pageable pageable) {
		if(!roleService.roleExists(type)){
			throw new ResourceNotFoundException("Unknown " + type  + " role name");
		}
		// Retrieve Interviewers
		List<User> interviewers = userRepository.findByRolesName(type, pageable);
		return interviewers.stream()
				.map(userMapper::toProfileEmail)
				.collect(Collectors.toList());
	}

	@Override
	public ProfileDto editProfile(
			UserDetails userDetails,
			Map<String, Object> fields,
			MultipartFile avatarImage
	) {
		var savedProfile = (User) userDetails;
		fields.forEach((key, value) -> {
			Field field = ReflectionUtils.findField(User.class, key);
            field.setAccessible(true);
			Class<?> type = field.getType();
			if (type.equals(LocalDate.class)) {
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				value = LocalDate.parse((String) value, formatter);
			} else if (type.equals(Gender.class)) {
				value = Gender.valueOf(((String) value).toUpperCase());
			}
			ReflectionUtils.setField(field, savedProfile, value);
			field.setAccessible(false);
		});
		if (avatarImage != null) {
			String fileFormat = getFileExtension(avatarImage.getOriginalFilename());
			long maxSize = 5 * 1024 * 1024; // 5MB
			if (avatarImage.getSize() > maxSize) {
				throw new FileFormatException(
					"Image size must be less than 5MB."
				);
			}
			if (!isSupportedImageFormat(fileFormat)) {
				throw new FileFormatException(
					"Unsupported file format: %s.".formatted(fileFormat)
				);
			}
			String uploadImageId = cloudinaryService.uploadImage(avatarImage, AVATAR_FOLDER);
			savedProfile.setAvatarImagePath(uploadImageId);
		}

		User savedUser = userRepository.save(savedProfile);

		ProfileDto profileDto = userMapper.toProfileDto(savedUser);
		profileDto.setAvatarImageUrl(
			cloudinaryService.getTransformedImageUrl(savedUser.getAvatarImagePath(), 200, 200));

		return profileDto;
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
		User user = userRepository.findById(id).orElseThrow(
			() -> new ResourceNotFoundException("User not found with id: " + id));

		// delete the user's avatar image from Cloudinary (if it exists)
		String avatarImagePath = user.getAvatarImagePath();
		if (avatarImagePath != null && !avatarImagePath.isEmpty()) {
			cloudinaryService.deleteImage(avatarImagePath);
		}
		// delete the user from the database
		userRepository.deleteById(id);
	}

    @Override
    public List<ProfileEmail> getAvailableInterviewer(MeetingTime meetingTime) {
		Set<Long> exclusionSet = getBusyInterviewerIn(meetingTime);
		Set<User> availableInterviewers;
		if (exclusionSet.isEmpty()) {
			availableInterviewers = userRepository.findByRolesName("INTERVIEWER");
		}
		else{
			availableInterviewers = userRepository.findByRolesNameAndIdNotIn("INTERVIEWER", exclusionSet);
		}
		return availableInterviewers
				.stream()
				.map(userMapper::toProfileEmail)
				.toList();
    }

	@Override
	public boolean isInterviewerAvailable(Long interviewerId, MeetingTime meetingTime) {
		return !(getBusyInterviewerIn(meetingTime).contains(interviewerId));
	}

	private Set<Long> getBusyInterviewerIn(MeetingTime meetingTime) {
		Set<MeetingView> meetings = meetingRepository.findDistinctByDateAndStartHourGreaterThanEqualAndEndHourLessThanEqual(
				meetingTime.getDate(),
				meetingTime.getStartHour(),
				meetingTime.getEndHour()
		);
		return meetings.stream()
				.map(MeetingView::getInterviewerId)
				.collect(Collectors.toSet());
	}
}
