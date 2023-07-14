package com.internship.jobportal.service.impl;

<<<<<<< HEAD
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.JobPostMapper;
=======
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.JobPostMapper;
import com.internship.jobportal.mapper.OfficeLocationMapper;
import com.internship.jobportal.model.Tag;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.JobPostService;
<<<<<<< HEAD
=======
import com.internship.jobportal.model.post.JobPost;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
<<<<<<< HEAD
import org.springframework.data.domain.Pageable;
=======
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobPostServiceImpl implements JobPostService {

    private final JobPostRepository jobPostRepository;
    private final TagRepository tagRepository;
    private final JobPostMapper jobPostMapper;
<<<<<<< HEAD
=======
    private final OfficeLocationMapper officeLocationMapper;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
    private final UserRepository userRepository;

    @Autowired
    public JobPostServiceImpl(
        JobPostRepository jobPostRepository, TagRepository tagRepository,
<<<<<<< HEAD
        JobPostMapper jobPostMapper, UserRepository userRepository
=======
        JobPostMapper jobPostMapper, OfficeLocationMapper officeLocationMapper,
        UserRepository userRepository
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
    ) {
        this.jobPostRepository = jobPostRepository;
        this.tagRepository = tagRepository;
        this.jobPostMapper = jobPostMapper;
<<<<<<< HEAD
        this.userRepository = userRepository;
    }

    public List<JobPostResponseDto> getJobPosts(int page, int size) {
        Pageable pageable = Pageable.ofSize(size).withPage(page);
=======
        this.officeLocationMapper = officeLocationMapper;
        this.userRepository = userRepository;
    }

    public List<JobPostResponse> getJobPosts(int page, int size) {
        Sort sortByCreatedDate = Sort.by(Sort.Direction.DESC, "createdAt");
        Pageable pageable = PageRequest.of(page, size, sortByCreatedDate);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        Page<JobPost> jobPostPage = jobPostRepository.findAll(pageable);

        return jobPostPage.getContent()
            .stream()
<<<<<<< HEAD
            .map(JobPostMapper.INSTANCE::jobPostToResponseDto)
=======
            .map(jobPostMapper::toJobPostToResponse)
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
            .collect(Collectors.toList());
    }


    @Override
<<<<<<< HEAD
    public JobPostResponseDto getJobPostById(Long id) {
=======
    public JobPostResponse getJobPostById(Long id) {
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        JobPost jobPost = jobPostRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Job Post not found with id: %s".formatted(id)
            ));
<<<<<<< HEAD
        return jobPostMapper.jobPostToResponseDto(jobPost);
    }

    @Override
    public JobPostResponseDto postGetPostBySalary(Integer expectedSalary) {
        JobPost jobPost = jobPostRepository.getPostBySalary(expectedSalary);
        return jobPostMapper.jobPostToResponseDto(jobPost);
    }

    @Override
    public List<JobPostResponseDto> getPostBySalaryRange(Integer minSalary, Integer maxSalary) {
        List<JobPost> jobPostList = jobPostRepository.getPostBySalaryRange(minSalary, maxSalary);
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
        Optional<User> account = userRepository.findById(1L);

        jobPost.setPostedBy(account.get());
=======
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
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        LocalDate now = LocalDate.now();
        jobPost.setCreatedAt(now);
        jobPost.setUpdatedAt(now);
        jobPost.setTags(tags);

        JobPost savedJobPost = jobPostRepository.save(jobPost);

<<<<<<< HEAD
        return jobPostMapper.jobPostToResponseDto(savedJobPost);
    }

    @Override
    public JobPostResponseDto updateJobPost(Long id, JobPostRequestDto jobPostRequestDto,
=======
        return jobPostMapper.toJobPostToResponse(savedJobPost);
    }

    @Override
    public JobPostResponse updateJobPost(Long id, JobPostRequest jobPostRequest,
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        List<Long> tagIds) {
        JobPost jobPost = jobPostRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Job Post not found with id: %s".formatted(id)
            ));

        List<Tag> tags = tagRepository.findAllById(tagIds);
<<<<<<< HEAD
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
=======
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
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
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
