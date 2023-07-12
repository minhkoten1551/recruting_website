package com.internship.jobportal.service;

import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface JobPostService {

    List<JobPostResponseDto> getJobPosts(int page, int size);

    JobPostResponseDto getJobPostById(Long id);

    JobPostResponseDto postGetPostBySalary(Integer expectedSalary);

    List<JobPostResponseDto> getPostBySalaryRange(Integer minSalary, Integer maxSalary);

    List<JobPostResponseDto> getPostByLocationName(String officeName);

    List<JobPostResponseDto> getPostByCreatedDate(LocalDate createdAt);

    JobPostResponseDto createJobPost(JobPostRequestDto requestDto, List<Long> tagIds);

    JobPostResponseDto updateJobPost(Long id, JobPostRequestDto requestDto, List<Long> tagIds);

    boolean deleteJobPost(Long id);
}
