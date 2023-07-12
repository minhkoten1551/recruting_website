package com.internship.jobportal.controller;

import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
import com.internship.jobportal.service.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/job-posts")
public class JobPostController {

    private final JobPostService jobPostService;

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

        return ResponseEntity.ok(jobPostResponseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPostResponseDto> getJobPostById(@PathVariable Long id) {
        JobPostResponseDto jobPostResponseDto = jobPostService.getJobPostById(id);
        if (jobPostResponseDto != null) {
            return ResponseEntity.ok(jobPostResponseDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/salary/{salary}")
    public ResponseEntity<JobPostResponseDto> getPostBySalary(@PathVariable Integer salary) {
        JobPostResponseDto jobPostResponseDto = jobPostService.postGetPostBySalary(salary);
        return ResponseEntity.ok(jobPostResponseDto);
    }

    @GetMapping("/salary/range")
    public ResponseEntity<List<JobPostResponseDto>> getPostBySalaryRange(@RequestParam(value = "min", required = false) Integer minsalary,
                                                                @RequestParam(value = "max", required = false) Integer maxsalary) {
        List<JobPostResponseDto> jobPostResponseDtoList = jobPostService.getPostBySalaryRange(minsalary, maxsalary);
        return ResponseEntity.ok(jobPostResponseDtoList);
    }
    
    @GetMapping("/location")
    public ResponseEntity<List<JobPostResponseDto>> getPostByLocationName(@RequestParam(value = "name", required = false) String name) {
        List<JobPostResponseDto> jobPostResponseDtoList = jobPostService.getPostByLocationName(name);
        return ResponseEntity.ok(jobPostResponseDtoList);
    }

    @GetMapping("/date")
    public ResponseEntity<List<JobPostResponseDto>> getPostByCreatedDate(@RequestParam(value = "created", required = false)
                                                                        String created) {
        LocalDate createdAt = null;
        if (created != null) {
            createdAt = LocalDate.parse(created);
        }
        List<JobPostResponseDto> jobPostResponseDtoList = jobPostService.getPostByCreatedDate(createdAt);
        return ResponseEntity.ok(jobPostResponseDtoList);
    }

    @PostMapping
    public ResponseEntity<JobPostResponseDto> createJobPost(
        @RequestBody JobPostRequestDto requestDto,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponseDto jobPostResponseDto = jobPostService.createJobPost(requestDto, tagIds);
        return ResponseEntity.status(HttpStatus.CREATED).body(jobPostResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPostResponseDto> updateJobPost(
        @PathVariable Long id,
        @RequestBody JobPostRequestDto requestDto,
        @RequestParam(name = "tag_ids") List<Long> tagIds
    ) {
        JobPostResponseDto updatedJobPost = jobPostService.updateJobPost(id, requestDto, tagIds);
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
