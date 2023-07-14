package com.internship.jobportal.controller;

import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.service.JobPostService;
import com.intership.jobportal.mapper.JobPostMapper;
import com.intership.jobportal.model.post.JobPost;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/job-posts")
public class JobPostController {

    private final JobPostService jobPostService;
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

        return ResponseEntity.ok(jobPostResponseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPostResponse> getJobPostById(@PathVariable Long id) {
        JobPostResponse jobPostResponseDto = jobPostService.getJobPostById(id);
        if (jobPostResponseDto != null) {
            return ResponseEntity.ok(jobPostResponseDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/salary/{salary}")
    public ResponseEntity<JobPostResponse> getPostBySalary(@PathVariable Integer salary) {
        JobPostResponse jobPostResponseDto = jobPostService.postGetPostBySalary(salary);
        return ResponseEntity.ok(jobPostResponseDto);
    }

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
        } else {
            jobPostList = jobPostRepository.findAll();
        }

        List<JobPostResponse> jobPostResponseDtoList = jobPostMapper.jobPostToResponseDtoList(jobPostList);
        return ResponseEntity.ok(jobPostResponseDtoList);
    }

    @PostMapping
    public ResponseEntity<JobPostResponse> createJobPost(
        @RequestBody JobPostRequest request,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponse jobPostResponseDto = jobPostService.createJobPost(request, tagIds);
        return ResponseEntity.status(HttpStatus.CREATED).body(jobPostResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPostResponse> updateJobPost(
        @PathVariable Long id,
        @RequestBody JobPostRequest requestDto,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponse updatedJobPost = jobPostService.updateJobPost(id, requestDto, tagIds);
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
