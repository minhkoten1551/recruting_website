package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationStatusRequest;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.ApplicationMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.repository.ApplicationRepository;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.service.ApplicationService;
import com.internship.jobportal.service.FirebaseService;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

	private final static String APPLIED_RESUME_FOLDER = "applied-resume/";

	private final ApplicationRepository applicationRepository;
	private final JobPostRepository jobPostRepository;
	private final ResumeRepository resumeRepository;
	private final ApplicationMapper applicationMapper;
	private final FirebaseService firebaseService;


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
		application.setIntroduction(request.getIntroduction());
		// create a copy of resume that is used for applying job
		String copiedFilePath = firebaseService.copyFileToNewLocation(resume.getFilePath(),
			APPLIED_RESUME_FOLDER);
		application.setResumeFilePath(copiedFilePath);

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
		applicationResponse.setCandidateId(savedApplication.getCandidate().getId());
		applicationResponse.setJobPostId(savedApplication.getJobPost().getId());
		applicationResponse.setResumeUrl(firebaseService.generateDownloadUrl(
			savedApplication.getResumeFilePath()));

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
		applicationResponse.setCandidateId(application.getCandidate().getId());
		applicationResponse.setJobPostId(application.getJobPost().getId());
		applicationResponse.setResumeUrl(firebaseService.generateDownloadUrl(
			application.getResumeFilePath()
		));

		return ResponseTemplate.<ApplicationResponse>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully found")
			.data(applicationResponse)
			.build();
	}

	@Override
	public ResponseTemplate<ApplicationResponse> updateApplicationStatus(Long id, ApplicationStatusRequest status) {
		Application application = applicationRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException(
				"Application not found with id: %s".formatted(id)
			));

		application.setStatus(ApplicationStatus.valueOf(status.getStatus().toUpperCase()));
		application.setUpdatedAt(LocalDateTime.now());
		// save the application to database
		Application savedApplication = applicationRepository.save(application);
		// map to response
		ApplicationResponse applicationResponse = applicationMapper
			.applicationToResponse(savedApplication);
		applicationResponse.setCandidateId(savedApplication.getCandidate().getId());
		applicationResponse.setJobPostId(savedApplication.getJobPost().getId());
		applicationResponse.setResumeUrl(firebaseService.generateDownloadUrl(
			savedApplication.getResumeFilePath()
		));

		return ResponseTemplate.<ApplicationResponse>builder()
			.code(HttpStatus.OK.value())
			.messages("Successfully updated the status")
			.data(applicationResponse)
			.build();
	}

	@Override
	public void deleteApplication(Long id) {
		Application application = applicationRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException(
				"Application not found with id: %s".formatted(id)
			));
		// delete the resume file from firebase storage
		firebaseService.deleteFile(application.getResumeFilePath());
		// delete the application from database
		applicationRepository.deleteById(application.getId());
	}
}
