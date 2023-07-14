package com.internship.jobportal.controller;

<<<<<<< HEAD
import com.internship.jobportal.service.JobPostService;
import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
=======
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.service.JobPostService;
import com.intership.jobportal.mapper.JobPostMapper;
import com.intership.jobportal.model.post.JobPost;
import java.time.LocalDate;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/job-posts")
public class JobPostController {

    private final JobPostService jobPostService;
<<<<<<< HEAD

    @Autowired
    public JobPostController(JobPostService jobPostService) {
        this.jobPostService = jobPostService;
    }

    @GetMapping
    public ResponseEntity<List<JobPostResponseDto>> getJobPosts(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<JobPostResponseDto> jobPostResponseDtos = jobPostService.getJobPosts(page, size);
=======
    private final JobPostRepository jobPostRepository;
    private final JobPostMapper jobPostMapper;

    @Autowired
    public JobPostController(JobPostService jobPostService, JobPostRepository jobPostRepository, JobPostMapper jobPostMapper) {
        this.jobPostService = jobPostService;
        this.jobPostRepository = jobPostRepository;
        this.jobPostMapper = jobPostMapper;
    }

    @GetMapping
    public ResponseEntity<List<JobPostResponse>> getJobPosts(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<JobPostResponse> jobPostResponseDtos = jobPostService.getJobPosts(page, size);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02

        return ResponseEntity.ok(jobPostResponseDtos);
    }

    @GetMapping("/{id}")
<<<<<<< HEAD
    public ResponseEntity<JobPostResponseDto> getJobPostById(@PathVariable Long id) {
        JobPostResponseDto jobPostResponseDto = jobPostService.getJobPostById(id);
=======
    public ResponseEntity<JobPostResponse> getJobPostById(@PathVariable Long id) {
        JobPostResponse jobPostResponseDto = jobPostService.getJobPostById(id);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        if (jobPostResponseDto != null) {
            return ResponseEntity.ok(jobPostResponseDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

<<<<<<< HEAD
    @GetMapping("/salary/{salary}")
    public ResponseEntity<JobPostResponseDto> getPostBySalary(@PathVariable Integer salary) {
        JobPostResponseDto jobPostResponseDto = jobPostService.postGetPostBySalary(salary);
        return ResponseEntity.ok(jobPostResponseDto);
    }

    @GetMapping("/salary/range")
    public ResponseEntity<List<JobPostResponseDto>> getPostBySalaryRange(@RequestParam(value = "minsalary", required = false) Integer minsalary,
                                                                @RequestParam(value = "maxsalary", required = false) Integer maxsalary) {
        List<JobPostResponseDto> jobPostResponseDtoList = jobPostService.getPostBySalaryRange(minsalary, maxsalary);
=======
    // @GetMapping("/salary/range")
    // public ResponseEntity<List<JobPostResponse>> getPostBySalaryRange(@RequestParam(value = "min", required = false) Integer minsalary,
    //                                                             @RequestParam(value = "max", required = false) Integer maxsalary) {
    //     List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostBySalaryRange(minsalary, maxsalary);
    //     return ResponseEntity.ok(jobPostResponseDtoList);
    // }
    
    // @GetMapping("/location")
    // public ResponseEntity<List<JobPostResponse>> getPostByLocationName(@RequestParam(value = "name", required = false) String name) {
    //     List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostByLocationName(name);
    //     return ResponseEntity.ok(jobPostResponseDtoList);
    // }

    // @GetMapping("/date")
    // public ResponseEntity<List<JobPostResponse>> getPostByCreatedDate(@RequestParam(value = "created", required = false)
    // LocalDate created) {
    //     List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostByCreatedDate(created);
    //     return ResponseEntity.ok(jobPostResponseDtoList);
    // }

    @GetMapping("/filter")
    public ResponseEntity<List<JobPostResponse>> filterPost(
        @RequestParam(value = "salary", required = false) Integer salary,
        @RequestParam(value = "min", required = false) Integer minsalary,
        @RequestParam(value = "max", required = false) Integer maxsalary,
        @RequestParam(value = "location", required = false) String location,
        @RequestParam(value = "created", required = false) String created
    ) {
        List<JobPost> jobPostList;

        if (minsalary != null && maxsalary != null) {
            jobPostList = jobPostRepository.getPostBySalaryRange(minsalary, maxsalary);
        } else if (location != null) {
            jobPostList = jobPostRepository.getPostByLocationName(location);
        } else if (created != null) {
            jobPostList = jobPostRepository.getPostByCreatedTime(LocalDate.parse(created));
        } else if (salary != null) {
            jobPostList = jobPostRepository.getPostBySalary(salary);
        } else {
            jobPostList = jobPostRepository.findAll();
        }

        List<JobPostResponse> jobPostResponseDtoList = jobPostMapper.toJobPostToResponseList(jobPostList);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        return ResponseEntity.ok(jobPostResponseDtoList);
    }

    @PostMapping
<<<<<<< HEAD
    public ResponseEntity<JobPostResponseDto> createJobPost(
        @RequestBody JobPostRequestDto requestDto,
        @RequestParam List<Long> tagIds
    ) {
        JobPostResponseDto jobPostResponseDto = jobPostService.createJobPost(requestDto, tagIds);
=======
    public ResponseEntity<JobPostResponse> createJobPost(
        @RequestBody JobPostRequest request,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponse jobPostResponseDto = jobPostService.createJobPost(request, tagIds);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        return ResponseEntity.status(HttpStatus.CREATED).body(jobPostResponseDto);
    }

    @PutMapping("/{id}")
<<<<<<< HEAD
    public ResponseEntity<JobPostResponseDto> updateJobPost(
        @PathVariable Long id,
        @RequestBody JobPostRequestDto requestDto,
        @RequestParam List<Long> tagIds
    ) {
        JobPostResponseDto updatedJobPost = jobPostService.updateJobPost(id, requestDto, tagIds);
=======
    public ResponseEntity<JobPostResponse> updateJobPost(
        @PathVariable Long id,
        @RequestBody JobPostRequest requestDto,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponse updatedJobPost = jobPostService.updateJobPost(id, requestDto, tagIds);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
        if (updatedJobPost != null) {
            return ResponseEntity.ok(updatedJobPost);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobPost(@PathVariable Long id) {
        boolean deleted = jobPostService.deleteJobPost(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
