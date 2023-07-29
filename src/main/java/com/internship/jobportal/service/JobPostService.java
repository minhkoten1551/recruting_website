package com.internship.jobportal.service;

<<<<<<< HEAD
<<<<<<< HEAD
import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
=======
=======
import com.internship.jobportal.dto.ResponseTemplate;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.dto.PaginatedResponseTemplate;
import java.time.LocalDate;
<<<<<<< HEAD
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
import java.time.LocalDateTime;
import org.springframework.core.io.Resource;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface JobPostService {

<<<<<<< HEAD
<<<<<<< HEAD
    List<JobPostResponseDto> getJobPosts(int page, int size);

    JobPostResponseDto getJobPostById(Long id);

    JobPostResponseDto postGetPostBySalary(Integer expectedSalary);

    List<JobPostResponseDto> getPostBySalaryRange(Integer minSalary, Integer maxSalary);

    JobPostResponseDto createJobPost(JobPostRequestDto requestDto, List<Long> tagIds);

    JobPostResponseDto updateJobPost(Long id, JobPostRequestDto requestDto, List<Long> tagIds);
=======
    List<JobPostResponse> getJobPosts(int page, int size);
=======
	PaginatedResponseTemplate<List<JobPostResponse>> getJobPosts(int page, int size);
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef

	ResponseTemplate<JobPostResponse> getJobPostById(Long id);

	List<JobPostResponse> postGetPostBySalary(Integer expectedSalary);

	List<JobPostResponse> getPostBySalaryRange(Integer minSalary, Integer maxSalary);

	List<JobPostResponse> getPostByMinSalary(Integer minSalary);

	List<JobPostResponse> getPostByMaxSalary(Integer maxSalary);

	List<JobPostResponse> getPostByLocationName(String officeName);

<<<<<<< HEAD
    JobPostResponse updateJobPost(Long id, JobPostRequest requestDto, List<Long> tagIds);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
	List<JobPostResponse> getPostByCreatedDate(LocalDate createdDate);
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef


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

	boolean deleteJobPost(Long id);
}
