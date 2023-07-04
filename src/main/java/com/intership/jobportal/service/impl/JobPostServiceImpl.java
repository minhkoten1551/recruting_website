package com.intership.jobportal.service.impl;

import com.intership.jobportal.dto.JobPostDto;
import com.intership.jobportal.exception.ResourceNotFound;
import com.intership.jobportal.mapper.JobPostMapper;
import com.intership.jobportal.model.JobPost;
import com.intership.jobportal.model.Tag;
import com.intership.jobportal.repository.JobPostRepository;
import com.intership.jobportal.repository.TagRepository;
import com.intership.jobportal.service.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobPostServiceImpl implements JobPostService {

    private final JobPostRepository jobPostRepository;
    private final TagRepository tagRepository;
    private final JobPostMapper jobPostMapper;

    @Autowired
    public JobPostServiceImpl(JobPostRepository jobPostRepository, TagRepository tagRepository, JobPostMapper jobPostMapper) {
        this.jobPostRepository = jobPostRepository;
        this.tagRepository = tagRepository;
        this.jobPostMapper = jobPostMapper;
    }

    public List<JobPostDto> getJobPosts(int page, int size) {
        Pageable pageable = Pageable.ofSize(size).withPage(page);
        Page<JobPost> jobPostPage = jobPostRepository.findAll(pageable);

        List<JobPostDto> jobPostDtos = jobPostPage.getContent()
                .stream()
                .map(jobPost -> JobPostMapper.INSTANCE.jobPostToDto(jobPost))
                .collect(Collectors.toList());

        return jobPostDtos;
    }


    @Override
    public JobPostDto getJobPostById(Long id) {
        JobPost jobPost = jobPostRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound(
                        "Job Post not found with id: %s".formatted(id)
                ));
        return  jobPostMapper.jobPostToDto(jobPost);
    }

    @Override
    public JobPostDto createJobPost(JobPost jobPost, List<Long> tagIds) {
        List<Tag> tags = tagRepository.findAllById(tagIds);
        jobPost.setTags(tags);
        JobPost savedJobPost = jobPostRepository.save(jobPost);

        return jobPostMapper.jobPostToDto(savedJobPost);
    }
}
