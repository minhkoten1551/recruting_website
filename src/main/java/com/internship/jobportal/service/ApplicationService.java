package com.internship.jobportal.service;


import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationStatusRequest;
import com.internship.jobportal.dto.post.ApplicationStatusResponse;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import java.util.List;
import org.springframework.stereotype.Service;


@Service
public interface ApplicationService {

	ResponseTemplate<ApplicationResponse> getApplicationById(Long id);

//	PaginatedResponseTemplate<List<ApplicationResponse>> getApplicationByCandidateId(Long candidateId, ApplicationStatus status, int page, int size);

	PaginatedResponseTemplate<List<ApplicationResponse>> getApplicationsByCandidateId(Long candidateId, String title, String status, int page, int size);

	PaginatedResponseTemplate<List<ApplicationResponse>> getApplications(String status, int page, int size);

	PaginatedResponseTemplate<List<ApplicationResponse>> getApplicationsByJobPostId(Long jobPostId, String title, String status, int page, int size);

	ResponseTemplate<ApplicationResponse> createApplication(ApplicationRequest request);

	ResponseTemplate<ApplicationStatusResponse> updateApplicationStatus(Long id,
		ApplicationStatusRequest status);

	ResponseTemplate<ApplicationResponse> deleteApplication(Long id);
}