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

	/**
	 * This method is used to get all the applications
	 *
	 * @param status The status of the application (optional)
	 * @param page The page number
	 * @param size The page size
	 * @return A ResponseTemplate containing the applications
	 */
	PaginatedResponseTemplate<List<ApplicationResponse>> getApplications(String status, int page, int size);

	/**
	 * This method is used to get the details of an application
	 *
	 * @param id The id of the application
	 * @return A ResponseTemplate containing the application details
	 */
	ResponseTemplate<ApplicationResponse> getApplicationById(Long id);

	/**
	 * This method is used to get all the applications of a candidate
	 *
	 * @param candidateId The id of the candidate
	 * @param resumeName The title of the resume (optional)
	 * @param status The status of the application (optional)
	 * @param page The page number
	 * @param size The page size
	 * @return A ResponseTemplate containing the list of applications
	 */
	PaginatedResponseTemplate<List<ApplicationResponse>> getApplicationsByCandidateId(Long candidateId, String resumeName, String status, int page, int size);

	/**
	 * This method is used to get all the applications of a job post
	 *
	 * @param jobPostId The id of the job post
	 * @param resumeName The title of the resume (optional)
	 * @param status The status of the application (optional)
	 * @param page The page number
	 * @param size The page size
	 * @return A ResponseTemplate containing the list of applications
	 */
	PaginatedResponseTemplate<List<ApplicationResponse>> getApplicationsByJobPostId(Long jobPostId, String resumeName, String status, int page, int size);

	/**
	 * This method is used to create a new application
	 *
	 * @param request The application to be created
	 * @return A ResponseTemplate containing the created application
	 */
	ResponseTemplate<ApplicationResponse> createApplication(ApplicationRequest request);

	/**
	 * This method is used to update the status of an application
	 *
	 * @param id The id of the application to be updated
	 * @param status The status of the application
	 * @return A ResponseTemplate containing the response for updated status
	 */
	ResponseTemplate<ApplicationStatusResponse> updateApplicationStatus(Long id,
		ApplicationStatusRequest status);

	/**
	 * This method is used to delete an application
	 *
	 * @param id The id of the application to be deleted
	 * @return A ResponseTemplate containing the response for deleted application
	 */
	ResponseTemplate<ApplicationResponse> deleteApplication(Long id);
}