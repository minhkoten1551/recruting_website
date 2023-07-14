package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.JobPostMapper;
import com.internship.jobportal.mapper.OfficeLocationMapper;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.JobPostService;
import com.internship.jobportal.model.post.JobPost;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobPostServiceImpl implements JobPostService {

    private final JobPostRepository jobPostRepository;
    private final TagRepository tagRepository;
    private final JobPostMapper jobPostMapper;
    private final OfficeLocationMapper officeLocationMapper;
    private final UserRepository userRepository;

    @Autowired
    public JobPostServiceImpl(
        JobPostRepository jobPostRepository, TagRepository tagRepository,
        JobPostMapper jobPostMapper, OfficeLocationMapper officeLocationMapper,
        UserRepository userRepository
    ) {
        this.jobPostRepository = jobPostRepository;
        this.tagRepository = tagRepository;
        this.jobPostMapper = jobPostMapper;
        this.officeLocationMapper = officeLocationMapper;
        this.userRepository = userRepository;
    }

    public List<JobPostResponse> getJobPosts(int page, int size) {
        Sort sortByCreatedDate = Sort.by(Sort.Direction.DESC, "createdAt");
        Pageable pageable = PageRequest.of(page, size, sortByCreatedDate);
        Page<JobPost> jobPostPage = jobPostRepository.findAll(pageable);

        return jobPostPage.getContent()
            .stream()
            .map(jobPostMapper::toJobPostToResponse)
            .collect(Collectors.toList());
    }


    @Override
    public JobPostResponse getJobPostById(Long id) {
        JobPost jobPost = jobPostRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Job Post not found with id: %s".formatted(id)
            ));
        return jobPostMapper.toJobPostToResponse(jobPost);
    }

    @Override
    public List<JobPostResponse> postGetPostBySalary(Integer expectedSalary) {
        List<JobPost> jobPostList = jobPostRepository.getPostBySalary(expectedSalary);
        if (jobPostList == null) {
            throw new ResourceNotFoundException("No Job Post Found with Salary: " + expectedSalary);
        }
        return jobPostMapper.toJobPostToResponseList(jobPostList);
    }

    @Override
    public List<JobPostResponse> getPostBySalaryRange(Integer minSalary, Integer maxSalary) {
        List<JobPost> jobPostList = jobPostRepository.getPostBySalaryRange(minSalary, maxSalary);
        if (jobPostList.isEmpty()) {
            throw new ResourceNotFoundException("No Job Post Found within Salary Range!");
        }
        return jobPostMapper.toJobPostToResponseList(jobPostList);
    }

    @Override
    public List<JobPostResponse> getPostByLocationName(String officeName) {
        List<JobPost> jobPostList = jobPostRepository.getPostByLocationName(officeName);
        if (jobPostList.isEmpty()) {
            throw new ResourceNotFoundException(
                "No Job Post Found with Location of: " + officeName);
        }
        return jobPostMapper.toJobPostToResponseList(jobPostList);
    }

    @Override
    public List<JobPostResponse> getPostByCreatedDate(LocalDate createdAt) {
        List<JobPost> jobPostList = jobPostRepository.getPostByCreatedTime(createdAt);
        if (jobPostList.isEmpty()) {
            throw new ResourceNotFoundException("No Job Post Found after: " + createdAt);
        }
        return jobPostMapper.toJobPostToResponseList(jobPostList);
    }

    @Override
    public JobPostResponse createJobPost(
        JobPostRequest jobPostRequest,
        List<Long> tagIds
    ) {
        List<Tag> tags = tagRepository.findAllById(tagIds);
        JobPost jobPost = jobPostMapper.toJobPostEntity(jobPostRequest);
        // TODO: Retrieve account information from the authenticated user's session and set it to the job post
        // Get a user for testing
        Optional<User> user = userRepository.findById(1L);

        jobPost.setPostedBy(user.get());
        LocalDate now = LocalDate.now();
        jobPost.setCreatedAt(now);
        jobPost.setUpdatedAt(now);
        jobPost.setTags(tags);

        JobPost savedJobPost = jobPostRepository.save(jobPost);

        return jobPostMapper.toJobPostToResponse(savedJobPost);
    }

    @Override
    public JobPostResponse updateJobPost(Long id, JobPostRequest jobPostRequest,
        List<Long> tagIds) {
        JobPost jobPost = jobPostRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Job Post not found with id: %s".formatted(id)
            ));

        List<Tag> tags = tagRepository.findAllById(tagIds);
        jobPost.setJobTitle(jobPostRequest.getJobTitle());
        jobPost.setJobDescription(jobPostRequest.getJobDescription());
        jobPost.setOfficeLocation(
            officeLocationMapper.toOfficeLocationEntity(jobPostRequest.getOfficeLocation())
        );
        jobPost.setStartDate(jobPostRequest.getStartDate());
        jobPost.setEndDate(jobPostRequest.getEndDate());
        jobPost.setExpectedSalary(jobPostRequest.getExpectedSalary());
        jobPost.setApplicationLimit(jobPostRequest.getApplicationLimit());
        jobPost.setEmploymentType(jobPostRequest.getEmploymentType());
        jobPost.setTags(tags);

        JobPost updatedJobPost = jobPostRepository.save(jobPost);
        return jobPostMapper.toJobPostToResponse(updatedJobPost);
    }

    @Override
    public boolean deleteJobPost(Long id) {
        if (jobPostRepository.existsById(id)) {
            jobPostRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
