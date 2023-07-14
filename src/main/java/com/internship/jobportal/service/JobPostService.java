package com.internship.jobportal.service;

<<<<<<< HEAD
import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
=======
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import java.time.LocalDate;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface JobPostService {

<<<<<<< HEAD
    List<JobPostResponseDto> getJobPosts(int page, int size);

    JobPostResponseDto getJobPostById(Long id);

    JobPostResponseDto postGetPostBySalary(Integer expectedSalary);

    List<JobPostResponseDto> getPostBySalaryRange(Integer minSalary, Integer maxSalary);

    JobPostResponseDto createJobPost(JobPostRequestDto requestDto, List<Long> tagIds);

    JobPostResponseDto updateJobPost(Long id, JobPostRequestDto requestDto, List<Long> tagIds);
=======
    List<JobPostResponse> getJobPosts(int page, int size);

    JobPostResponse getJobPostById(Long id);

    List<JobPostResponse> postGetPostBySalary(Integer expectedSalary);

    List<JobPostResponse> getPostBySalaryRange(Integer minSalary, Integer maxSalary);

    List<JobPostResponse> getPostByLocationName(String officeName);

    List<JobPostResponse> getPostByCreatedDate(LocalDate createdAt);

    JobPostResponse createJobPost(JobPostRequest requestDto, List<Long> tagIds);

    JobPostResponse updateJobPost(Long id, JobPostRequest requestDto, List<Long> tagIds);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02

    boolean deleteJobPost(Long id);
}
