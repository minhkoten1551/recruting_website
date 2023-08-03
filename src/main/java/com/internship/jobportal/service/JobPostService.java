package com.internship.jobportal.service;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.exception.FileFormatException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface JobPostService {

	/**
	 * @param page: The page number for pagination
	 * @param size: The number of job posts for each page
	 * @return The list of job posts and metadata of the pagination
	 */
	PaginatedResponseTemplate<List<JobPostResponse>> getJobPosts(int page, int size);

	/**
	 * @param id: The id of the job post
	 * @return The job post with the given id
	 * @throws ResourceNotFoundException if the job post with the given id is not found
	 */
	ResponseTemplate<JobPostResponse> getJobPostById(Long id);

	List<JobPostResponse> postGetPostBySalary(Integer expectedSalary);

	List<JobPostResponse> getPostBySalaryRange(Integer minSalary, Integer maxSalary);

	List<JobPostResponse> getPostByMinSalary(Integer minSalary);

	List<JobPostResponse> getPostByMaxSalary(Integer maxSalary);

	List<JobPostResponse> getPostByLocationName(String officeName);

	List<JobPostResponse> getPostByCreatedDate(LocalDate createdDate);

	/**
	 * @param data:      The job post data contains the information of the job post
	 * @param imageFile: The icon image of the job post
	 * @return The created job post
	 * @throws FileFormatException if the icon image is not supported
	 */
	ResponseTemplate<JobPostResponse> createJobPost(JobPostRequest data,
													MultipartFile imageFile);


	/**
	 * This method is used to search for job posts by keyword, location, employment type, salary,
	 * tags, and sort the results by createdDate or expectedSalary with pagination. It uses the Spring
	 * Data JPA Specification to build the query.
	 *
	 * @param keyword:        The search keyword on job title (case-insensitive)
	 * @param location:       The location of the job (City)
	 * @param employmentType: The employment type of the job
	 * @param salary:         The minimum salary
	 * @param sortBy:         The field need to sorted (createdDate, expectedSalary)
	 * @param sortDirection:  Descending by default (asc, desc)
	 * @param tags:           The list of tag names to filter
	 * @param page:           The page number for pagination
	 * @param size:           The number of job posts for each page
	 * @return: The list of job posts and metadata of the search result
	 */
	PaginatedResponseTemplate<List<JobPostResponse>> searchJobPosts(String keyword, String location,
																	String employmentType, Integer salary,
																	String sortBy, String sortDirection, List<String> tags, int page, int size);

	PaginatedResponseTemplate<List<JobPostResponse>> advancedSearchJobPosts(String keyword, String location,
																			String employmentType, Integer salary,
																			String sortBy, String sortDirection, List<String> tags, int page, int size);

	/**
	 * @param id:             The id of the job post
	 * @param jobPostRequest: The job post data contains the information of the job post
	 * @param iconImage:      The icon image of the job post
	 * @return The job post with updated information
	 * @throws ResourceNotFoundException if the job post with the given id is not found
	 * @throws FileFormatException       if the icon image is not supported
	 */
	ResponseTemplate<JobPostResponse> updateJobPost(Long id, JobPostRequest jobPostRequest,
													MultipartFile iconImage);

	/**
	 * This method is used to delete a job post by id, and delete the icon image from Cloudinary,
	 * and delete the job post from Elasticsearch
	 *
	 * @param id: The id of the job post
	 * @return The response template with the message of the result
	 * @throws ResourceNotFoundException if the job post with the given id is not found
	 */
	ResponseTemplate<JobPostResponse> deleteJobPost(Long id);
}
