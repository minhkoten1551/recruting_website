package com.internship.jobportal.controller;

import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.service.JobPostService;
import java.time.LocalDate;
import java.util.ArrayList;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/job-posts")
public class JobPostController {

    private final JobPostService jobPostService;

    @GetMapping(headers = HttpHeaders.AUTHORIZATION)
    public ResponseEntity<List<JobPostResponse>> getJobPosts(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<JobPostResponse> jobPostResponseDtos = jobPostService.getJobPosts(page, size);

        return ResponseEntity.ok(jobPostResponseDtos);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<JobPostResponse> getJobPostById(@PathVariable Long id) {
        JobPostResponse jobPostResponseDto = jobPostService.getJobPostById(id);
        if (jobPostResponseDto != null) {
            return ResponseEntity.ok(jobPostResponseDto);
        } else {
            return ResponseEntity.notFound().build();
        }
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

    @GetMapping(value = "/filter")
    public ResponseEntity<List<JobPostResponse>> filterPost(
        @RequestParam(value = "salary", required = false) Integer salary,
        @RequestParam(value = "min", required = false) Integer minsalary,
        @RequestParam(value = "max", required = false) Integer maxsalary,
        @RequestParam(value = "location", required = false) String location,
        @RequestParam(value = "created", required = false) String created
    ) {
        List<JobPost> jobPostList;

        if (minsalary != null && maxsalary != null) {
            List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostBySalaryRange(minsalary, maxsalary);
            return ResponseEntity.ok(jobPostResponseDtoList);
        } else if (location != null) {
            List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostByLocationName(location);
            return ResponseEntity.ok(jobPostResponseDtoList);
        } else if (created != null) {
            List<JobPostResponse> jobPostResponseDtoList = jobPostService.getPostByCreatedDate(LocalDate.parse(created));
            return ResponseEntity.ok(jobPostResponseDtoList);
        } else if (salary != null) {
            List<JobPostResponse> jobPostResponseDtoList = jobPostService.postGetPostBySalary(salary);
            return ResponseEntity.ok(jobPostResponseDtoList);
        }

        return ResponseEntity.ok(new ArrayList<>());        // return blank list if none of the condition satisfied
    }

    @PostMapping(headers = HttpHeaders.AUTHORIZATION)
    public ResponseEntity<JobPostResponse> createJobPost(
        @RequestBody JobPostRequest request,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponse jobPostResponseDto = jobPostService.createJobPost(request, tagIds);
        return ResponseEntity.status(HttpStatus.CREATED).body(jobPostResponseDto);
    }

    @PutMapping(value = "/{id}", headers = HttpHeaders.AUTHORIZATION)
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

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteJobPost(@PathVariable Long id) {
        boolean deleted = jobPostService.deleteJobPost(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
