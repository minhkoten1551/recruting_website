package com.intership.jobportal.controller;

import com.intership.jobportal.dto.JobPostDto;
import com.intership.jobportal.model.JobPost;
import com.intership.jobportal.model.Tag;
import com.intership.jobportal.service.JobPostService;
import com.intership.jobportal.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/job-posts")
public class JobPostController {
    private final JobPostService jobPostService;

    @Autowired
    public JobPostController(JobPostService jobPostService) {
        this.jobPostService = jobPostService;
    }

    @GetMapping
    public ResponseEntity<List<JobPostDto>> getJobPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        List<JobPostDto> jobPosts = jobPostService.getJobPosts(page, size);

        return ResponseEntity.ok(jobPosts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPostDto> getJobPostById(@PathVariable Long id) {
        JobPostDto jobPost = jobPostService.getJobPostById(id);
        if (jobPost != null) {
            return ResponseEntity.ok(jobPost);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<JobPostDto> createJobPost(
            @RequestBody JobPost jobPost,
            @RequestParam List<Long> tagIds
    ) {
        JobPostDto createdJobPost = jobPostService.createJobPost(jobPost, tagIds);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdJobPost);
    }
}
