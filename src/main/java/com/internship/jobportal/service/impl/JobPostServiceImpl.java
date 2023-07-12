package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.JobPostMapper;
import com.internship.jobportal.model.Account;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.repository.AccountRepository;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.service.JobPostService;
import com.internship.jobportal.dto.post.JobPostResponseDto;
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
    private final AccountRepository accountRepository;

    @Autowired
    public JobPostServiceImpl(
        JobPostRepository jobPostRepository, TagRepository tagRepository,
        JobPostMapper jobPostMapper, AccountRepository accountRepository
    ) {
        this.jobPostRepository = jobPostRepository;
        this.tagRepository = tagRepository;
        this.jobPostMapper = jobPostMapper;
        this.accountRepository = accountRepository;
    }

    public List<JobPostResponseDto> getJobPosts(int page, int size) {
        Sort sortByCreatedDate = Sort.by(Sort.Direction.DESC, "createdDate");
        Pageable pageable = PageRequest.of(page, size, sortByCreatedDate);;
        Page<JobPost> jobPostPage = jobPostRepository.findAll(pageable);

        return jobPostPage.getContent()
            .stream()
            .map(JobPostMapper.INSTANCE::jobPostToResponseDto)
            .collect(Collectors.toList());
    }


    @Override
    public JobPostResponseDto getJobPostById(Long id) {
        JobPost jobPost = jobPostRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Job Post not found with id: %s".formatted(id)
            ));
        return jobPostMapper.jobPostToResponseDto(jobPost);
    }

    @Override
    public JobPostResponseDto postGetPostBySalary(Integer expectedSalary) {
        JobPost jobPost = jobPostRepository.getPostBySalary(expectedSalary);
        if (jobPost == null) {
            throw new ResourceNotFoundException("No Job Post Found with Salary: " + expectedSalary);
        }
        return jobPostMapper.jobPostToResponseDto(jobPost);
    }

    @Override
    public List<JobPostResponseDto> getPostBySalaryRange(Integer minSalary, Integer maxSalary) {
        List<JobPost> jobPostList = jobPostRepository.getPostBySalaryRange(minSalary, maxSalary);
        if (jobPostList.isEmpty()) {
            throw new ResourceNotFoundException("No Job Post Found within Salary Range!");
        }
        return jobPostMapper.jobPostToResponseDtoList(jobPostList);
    }

    @Override
    public List<JobPostResponseDto> getPostByLocationName(String officeName) {
        List<JobPost> jobPostList = jobPostRepository.getPostByLocationName(officeName);
        if (jobPostList.isEmpty()) {
            throw new ResourceNotFoundException("No Job Post Found with Location of: " + officeName);
        }
        return jobPostMapper.jobPostToResponseDtoList(jobPostList);
    }

    @Override
    public List<JobPostResponseDto> getPostByCreatedDate(LocalDate createdAt) {
        List<JobPost> jobPostList = jobPostRepository.getPostByCreatedTime(createdAt);
        if (jobPostList.isEmpty()) {
            throw new ResourceNotFoundException("No Job Post Found after: " + createdAt);
        }
        return jobPostMapper.jobPostToResponseDtoList(jobPostList);
    }

    @Override
    public JobPostResponseDto createJobPost(
        JobPostRequestDto jobPostRequestDto,
        List<Long> tagIds
    ) {
        List<Tag> tags = tagRepository.findAllById(tagIds);
        JobPost jobPost = jobPostMapper.toJobPostEntity(jobPostRequestDto);
        // TODO: Retrieve account information from the authenticated user's session and set it to the job post
        // Get a user for testing
        Optional<Account> account = accountRepository.findById(1L);

        jobPost.setPostedBy(account.get());
        LocalDate now = LocalDate.now();
        jobPost.setCreatedAt(now);
        jobPost.setUpdatedAt(now);
        jobPost.setTags(tags);

        JobPost savedJobPost = jobPostRepository.save(jobPost);

        return jobPostMapper.jobPostToResponseDto(savedJobPost);
    }

    @Override
    public JobPostResponseDto updateJobPost(Long id, JobPostRequestDto jobPostRequestDto,
        List<Long> tagIds) {
        JobPost jobPost = jobPostRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Job Post not found with id: %s".formatted(id)
            ));

        List<Tag> tags = tagRepository.findAllById(tagIds);
        jobPost.setJobTitle(jobPostRequestDto.getJobTitle());
        jobPost.setJobDescription(jobPostRequestDto.getJobDescription());
        jobPost.setOfficeLocation(
            jobPostMapper.toOfficeLocationEntity(jobPostRequestDto.getOfficeLocation())
        );
        jobPost.setStartDate(jobPostRequestDto.getStartDate());
        jobPost.setEndDate(jobPostRequestDto.getEndDate());
        jobPost.setExpectedSalary(jobPostRequestDto.getExpectedSalary());
        jobPost.setApplicationLimit(jobPostRequestDto.getApplicationLimit());
        jobPost.setEmploymentType(jobPostRequestDto.getEmploymentType());
        jobPost.setTags(tags);

        JobPost updatedJobPost = jobPostRepository.save(jobPost);
        return jobPostMapper.jobPostToResponseDto(updatedJobPost);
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
