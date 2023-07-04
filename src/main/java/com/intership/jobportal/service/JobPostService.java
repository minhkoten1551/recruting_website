package com.intership.jobportal.service;

import com.intership.jobportal.dto.JobPostDto;
import com.intership.jobportal.model.JobPost;
import com.intership.jobportal.model.Tag;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface JobPostService {
    List<JobPostDto> getJobPosts(int page, int size);
    JobPostDto getJobPostById(Long id);
    JobPostDto createJobPost(JobPost jobPost, List<Long> tagIds);
}
