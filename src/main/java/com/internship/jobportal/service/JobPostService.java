package com.internship.jobportal.service;

import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface JobPostService {

    List<JobPostResponse> getJobPosts(int page, int size);

    JobPostResponse getJobPostById(Long id);

    List<JobPostResponseDto> postGetPostBySalary(Integer expectedSalary);

    List<JobPostResponse> getPostBySalaryRange(Integer minSalary, Integer maxSalary);

    List<JobPostResponse> getPostByLocationName(String officeName);

    List<JobPostResponse> getPostByCreatedDate(LocalDate createdAt);

    JobPostResponse createJobPost(JobPostRequest requestDto, List<Long> tagIds);

    JobPostResponse updateJobPost(Long id, JobPostRequest requestDto, List<Long> tagIds);

    boolean deleteJobPost(Long id);
}
