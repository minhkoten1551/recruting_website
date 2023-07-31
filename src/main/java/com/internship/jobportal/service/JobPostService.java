package com.internship.jobportal.service;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.dto.PaginatedResponseTemplate;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface JobPostService {

	PaginatedResponseTemplate<List<JobPostResponse>> getJobPosts(int page, int size);

	ResponseTemplate<JobPostResponse> getJobPostById(Long id);

	List<JobPostResponse> postGetPostBySalary(Integer expectedSalary);

	List<JobPostResponse> getPostBySalaryRange(Integer minSalary, Integer maxSalary);

	List<JobPostResponse> getPostByMinSalary(Integer minSalary);

	List<JobPostResponse> getPostByMaxSalary(Integer maxSalary);

	List<JobPostResponse> getPostByLocationName(String officeName);

	List<JobPostResponse> getPostByCreatedDate(LocalDate createdDate);


	ResponseTemplate<JobPostResponse> createJobPost(JobPostRequest jobPostRequest,
													MultipartFile imageFile);

	PaginatedResponseTemplate<List<JobPostResponse>> searchJobPosts(String keyword, String location,
																	String employmentType, Integer salary,
																	String sortBy, String sortDirection, List<String> tags, int page, int size);

	PaginatedResponseTemplate<List<JobPostResponse>> advancedSearchJobPosts(String keyword, String location,
																			String employmentType, Integer salary,
																			String sortBy, String sortDirection, List<String> tags, int page, int size);

	ResponseTemplate<JobPostResponse> updateJobPost(Long id, JobPostRequest jobPostRequest,
													MultipartFile imageFile);

	ResponseTemplate<JobPostResponse> deleteJobPost(Long id);
}
