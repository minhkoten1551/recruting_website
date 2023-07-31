package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ProfileDto;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationStatusRequest;
import com.internship.jobportal.dto.post.ApplicationStatusResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.ApplicationMapper;
import com.internship.jobportal.mapper.ResumeMapper;
import com.internship.jobportal.mapper.UserMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.repository.ApplicationRepository;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.ApplicationService;
import com.internship.jobportal.service.CloudinaryService;
import com.internship.jobportal.service.FirebaseService;
import jakarta.mail.internet.MimeMessage;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

	private final static String APPLIED_RESUME_FOLDER = "applied-resume/";

	private final UserRepository userRepository;
	private final ApplicationRepository applicationRepository;
	private final JobPostRepository jobPostRepository;
	private final ResumeRepository resumeRepository;
	private final ApplicationMapper applicationMapper;
	private final UserMapper userMapper;
	private final ResumeMapper resumeMapper;
	private final FirebaseService firebaseService;
	private final CloudinaryService cloudinaryService;

	private final JavaMailSender mailSender;

	@Value("${spring.mail.username}")
	private String fromEmail;

//	public ResponseTemplate<ApplicationResponse> findResume(long id) {
//		var find = from(
//			applicationRepository
//				.findById(id)
//				.orElseThrow(
//					() -> new ResourceNotFoundException(String.format("Unknown id %s", id)))
//		);
//		return ResponseTemplate.<ApplicationResponse>builder()
//			.code(HttpStatus.CREATED.value())
//			.messages("Successfully found")
//			.data(find)
//			.build();
//	}

//	public ResponseTemplate<ApplicationResponse> findPost(long id) {
//		var findPost = from(
//			applicationRepository
//				.findById(id)
//				.orElseThrow(
//					() -> new ResourceNotFoundException(String.format("Unknown id %s", id)))
//		);
//		return ResponseTemplate.<ApplicationResponse>builder()
//			.code(HttpStatus.CREATED.value())
//			.messages("Successfully found")
//			.data(findPost)
//			.build();
//	}

//	private ApplicationResponse from(Application application) {
//		return new ApplicationResponse(
//			application.getId(),
//			application.getJobPost(),
//			application.getResume(),
//			application.getStatus()
//		);
//	}



	@Override
	public ResponseTemplate<ApplicationResponse> createApplication(ApplicationRequest request) {
		JobPost jobPost = jobPostRepository.findById(request.getJobPostId())
			.orElseThrow(() -> new ResourceNotFoundException(
				"JobPost not found with id: %s".formatted(request.getJobPostId())
			));
		Resume resume = resumeRepository.findById(request.getResumeId())
			.orElseThrow(() -> new ResourceNotFoundException(
				"Resume not found with id: %s".formatted(request.getResumeId())
			));
		// check if the user has already applied for this job
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = ((User) auth.getPrincipal());

		if (applicationRepository.existsApplicationByCandidateIdAndJobPostId(
			user.getId(), jobPost.getId())) {
			return ResponseTemplate.<ApplicationResponse>builder()
				.code(HttpStatus.BAD_REQUEST.value())
				.messages("You have already applied for this job")
				.build();
		}

		Application application = applicationMapper.requestToApplication(request);
		application.setJobPost(jobPost);
		application.setIntroduction(request.getIntroduction().trim());
		// set resume
		application.setResume(resume);
		// set the current user as the candidate
		application.setCandidate(user);
		// set the status of application to NEW (default)
		application.setStatus(ApplicationStatus.NEW);
		// set the created and updated time
		application.setCreatedAt(java.time.LocalDateTime.now());
		application.setUpdatedAt(java.time.LocalDateTime.now());
		// save the application to database
		Application savedApplication = applicationRepository.save(application);
		// map to response
		ApplicationResponse applicationResponse = applicationMapper
			.applicationToResponse(savedApplication);
		applicationResponse.setJobPostId(savedApplication.getJobPost().getId());
		// set candidate
		ProfileDto profileDto = userMapper.toProfileDto(user);
		profileDto.setAvatarImageUrl(cloudinaryService
			.getTransformedImageUrl(user.getAvatarImagePath(), 200, 200));
		applicationResponse.setCandidate(profileDto);
		// set resume
		ResumeDto resumeDto = resumeMapper.toResumeDto(savedApplication.getResume());
		resumeDto.setViewUrl(firebaseService
			.generateDownloadUrl(savedApplication.getResume().getFilePath()));
		applicationResponse.setResume(resumeDto);

		return ResponseTemplate.<ApplicationResponse>builder()
			.code(HttpStatus.CREATED.value())
			.messages("Successfully applied")
			.data(applicationResponse)
			.build();
	}

	@Override
	public ResponseTemplate<ApplicationResponse> getApplicationById(Long id) {
		Application application = applicationRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException(
				"Application not found with id: %s".formatted(id)
			));
		// map to response
		ApplicationResponse applicationResponse = applicationMapper
			.applicationToResponse(application);
		applicationResponse.setJobPostId(application.getJobPost().getId());
		// set candidate
		ProfileDto profileDto = userMapper.toProfileDto(application.getCandidate());
		profileDto.setAvatarImageUrl(cloudinaryService
			.getTransformedImageUrl(application.getCandidate().getAvatarImagePath(), 200, 200));
		applicationResponse.setCandidate(profileDto);
		// set resume
		ResumeDto resumeDto = resumeMapper.toResumeDto(application.getResume());
		resumeDto.setViewUrl(firebaseService
			.generateDownloadUrl(application.getResume().getFilePath()));
		applicationResponse.setResume(resumeDto);

		return ResponseTemplate.<ApplicationResponse>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully found")
			.data(applicationResponse)
			.build();
	}

	@Override
	public PaginatedResponseTemplate<List<ApplicationResponse>> getApplicationsByCandidateId(
		Long candidateId, String title, String status, int page, int size) {
		if (!userRepository.existsById(candidateId)) {
			throw new ResourceNotFoundException(
				"Candidate not found with id: %s".formatted(candidateId)
			);
		}
		Specification<Application> specification = Specification.where(null);
		specification = specification.and((root, query, criteriaBuilder) -> criteriaBuilder
			.equal(root.get("candidate").get("id"), candidateId));

		if (title != null && !title.isBlank()) {
			specification = specification.and((root, query, criteriaBuilder) -> criteriaBuilder
				.like(criteriaBuilder.lower(root.get("resume").get("resumeName")),
					"%%%s%%".formatted(title.toLowerCase())));
		}

		if (status != null && !status.isBlank()) {
			specification = specification.and((root, query, criteriaBuilder) -> criteriaBuilder
				.equal(root.get("status"), ApplicationStatus.valueOf(status.toUpperCase())));
		}

		PageRequest pageRequest = PageRequest.of(page - 1, size);
		Page<Application> applications = applicationRepository
			.findAll(specification, pageRequest);

		List<ApplicationResponse> applicationResponseList = applications.stream()
			.map(
				// map each application to response and set resume url
				application -> {
					ApplicationResponse applicationResponse = applicationMapper
						.applicationToResponse(application);
					ProfileDto profileDto = userMapper
						.toProfileDto(application.getCandidate());
					profileDto.setAvatarImageUrl(
						cloudinaryService.getTransformedImageUrl(
							application.getCandidate().getAvatarImagePath(), 200, 200));
					applicationResponse.setCandidate(profileDto);
					applicationResponse.setJobPostId(application.getJobPost().getId());
					// set resume
					ResumeDto resumeDto = resumeMapper
						.toResumeDto(application.getResume());
					resumeDto.setViewUrl(firebaseService
						.generateDownloadUrl(application.getResume().getFilePath()));
					applicationResponse.setResume(resumeDto);
					return applicationResponse;
				}
			)
			.toList();

		return PaginatedResponseTemplate.<List<ApplicationResponse>>builder()
			.code(HttpStatus.OK.value())
			.message("Successfully found")
			.data(applicationResponseList)
			.pageNumber(page)
			.pageSize(size)
			.totalPages(applications.getTotalPages())
			.totalElements(applications.getTotalElements())
			.build();
	}

	@Override
	public PaginatedResponseTemplate<List<ApplicationResponse>> getApplications(String status,
		int page, int size) {
		Specification<Application> specification = Specification.where(null);

		if (status != null && !status.isBlank()) {
			specification = specification.and((root, query, criteriaBuilder) -> criteriaBuilder
				.equal(root.get("status"), ApplicationStatus.valueOf(status.toUpperCase())));
		}

		PageRequest pageRequest = PageRequest.of(page - 1, size);
		Page<Application> applicationPage = applicationRepository
			.findAll(specification, pageRequest);

		List<ApplicationResponse> applicationResponseList = applicationPage.stream()
			.map(
				// map each application to response and set resume url
				application -> {
					ApplicationResponse applicationResponse = applicationMapper
						.applicationToResponse(application);
					ProfileDto profileDto = userMapper
						.toProfileDto(application.getCandidate());
					profileDto.setAvatarImageUrl(
						cloudinaryService.getTransformedImageUrl(
							application.getCandidate().getAvatarImagePath(), 200, 200));
					applicationResponse.setCandidate(profileDto);
					applicationResponse.setJobPostId(application.getJobPost().getId());
					// set resume
					ResumeDto resumeDto = resumeMapper
						.toResumeDto(application.getResume());
					resumeDto.setViewUrl(firebaseService
						.generateDownloadUrl(application.getResume().getFilePath()));
					applicationResponse.setResume(resumeDto);
					return applicationResponse;
				}
			)
			.toList();

		return PaginatedResponseTemplate.<List<ApplicationResponse>>builder()
			.code(HttpStatus.OK.value())
			.message("Successfully found")
			.data(applicationResponseList)
			.pageNumber(page)
			.pageSize(size)
			.totalPages(applicationPage.getTotalPages())
			.totalElements(applicationPage.getTotalElements())
			.build();
	}

	@Override
	public PaginatedResponseTemplate<List<ApplicationResponse>> getApplicationsByJobPostId(
		Long jobPostId, String title, String status, int page, int size) {
		if (!jobPostRepository.existsById(jobPostId)) {
			throw new ResourceNotFoundException(
				"JobPost not found with id: %s".formatted(jobPostId)
			);
		}
		Specification<Application> specification = Specification.where(null);
		specification = specification.and((root, query, criteriaBuilder) -> criteriaBuilder
			.equal(root.get("jobPost").get("id"), jobPostId));

		if (title != null && !title.isBlank()) {
			specification = specification.and((root, query, criteriaBuilder) -> criteriaBuilder
				.like(criteriaBuilder.lower(root.get("resume").get("resumeName")),
					"%%%s%%".formatted(title.toLowerCase())));
		}

		if (status != null && !status.isBlank()) {
			specification = specification.and((root, query, criteriaBuilder) -> criteriaBuilder
				.equal(root.get("status"), ApplicationStatus.valueOf(status.toUpperCase())));
		}

		PageRequest pageRequest = PageRequest.of(page - 1, size);

		Page<Application> applications = applicationRepository
			.findAll(specification, pageRequest);

		List<ApplicationResponse> applicationResponseList = applications.stream()
			.map(
				// map each application to response and set resume url
				application -> {
					ApplicationResponse applicationResponse = applicationMapper
						.applicationToResponse(application);
					ProfileDto profileDto = userMapper
						.toProfileDto(application.getCandidate());
					profileDto.setAvatarImageUrl(
						cloudinaryService.getTransformedImageUrl(
							application.getCandidate().getAvatarImagePath(), 200, 200));
					applicationResponse.setCandidate(profileDto);
					applicationResponse.setJobPostId(application.getJobPost().getId());
					ResumeDto resumeDto = resumeMapper
						.toResumeDto(application.getResume());
					resumeDto.setViewUrl(firebaseService
						.generateDownloadUrl(application.getResume().getFilePath()));
					applicationResponse.setResume(resumeDto);
					return applicationResponse;
				}
			)
			.toList();

		return PaginatedResponseTemplate.<List<ApplicationResponse>>builder()
			.code(HttpStatus.OK.value())
			.message("Successfully found")
			.data(applicationResponseList)
			.pageNumber(page)
			.pageSize(size)
			.totalPages(applications.getTotalPages())
			.totalElements(applications.getTotalElements())
			.build();
	}

	@Override
	public ResponseTemplate<ApplicationStatusResponse> updateApplicationStatus(Long id,
		ApplicationStatusRequest status) {
		Application application = applicationRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException(
				"Application not found with id: %s".formatted(id)
			));

		application.setStatus(ApplicationStatus.valueOf(status.getStatus().trim().toUpperCase()));
		application.setUpdatedAt(LocalDateTime.now());
		// save the application to database
		Application savedApplication = applicationRepository.save(application);
		// map to response
		ApplicationStatusResponse statusResponse = applicationMapper
			.applicationToStatusResponse(savedApplication);
		statusResponse.setJobPostId(savedApplication.getJobPost().getId());
		statusResponse.setCandidateId(savedApplication.getCandidate().getId());
		statusResponse.setResumeId(savedApplication.getResume().getId());

		// Send email to the candidate to update status
		sendUpdate(savedApplication);

		return ResponseTemplate.<ApplicationStatusResponse>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully updated the status")
			.data(statusResponse)
			.build();
	}

	private void sendUpdate(Application application) {
		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();

			MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
			mimeMessageHelper.setFrom(fromEmail);
			mimeMessageHelper.setTo(application.getCandidate().getEmail());
			mimeMessageHelper.setSubject("Update Application Status");
			mimeMessageHelper.setText("Dear " + application.getCandidate().getFirstName()
				+ " " + application.getCandidate().getLastName() + ","
				+ "\nThis is an update for your application status:"
				+ "\nJob title: " + application.getJobPost().getJobTitle()
				+ "\nDescription: " + application.getJobPost().getJobDescription()
				+ "\n\nUpdated status: " + application.getStatus()
				+ "\n\nThis is an auto-reply email. Please do not reply. Thank you for your attention!");

			mailSender.send(mimeMessage);

			System.out.println("Email sent successfully!");

		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public ResponseTemplate<ApplicationResponse> deleteApplication(Long id) {
		Application application = applicationRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException(
				"Application not found with id: %s".formatted(id)
			));
		// delete the application from database
		applicationRepository.deleteById(application.getId());

		return ResponseTemplate.<ApplicationResponse>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully deleted the application")
			.build();
	}
}
