//package com.internship.jobportal.service.impl;
//
//import com.internship.jobportal.dto.ResponseTemplate;
//import com.internship.jobportal.dto.StatusDto;
//import com.internship.jobportal.dto.post.ApplicationRequest;
//import com.internship.jobportal.dto.post.ApplicationDto;
//import com.internship.jobportal.dto.post.ApplicationResponse;
//import com.internship.jobportal.exception.ResourceNotFoundException;
//import com.internship.jobportal.mapper.ApplicationMapper;
//import com.internship.jobportal.model.candidate.Resume;
//import com.internship.jobportal.model.meeting.Status;
//import com.internship.jobportal.model.cv.Application;
//import com.internship.jobportal.model.post.JobPost;
//import com.internship.jobportal.repository.ApplicationRepository;
//import com.internship.jobportal.repository.JobPostRepository;
//import com.internship.jobportal.repository.ResumeRepository;
//import com.internship.jobportal.repository.StatusRepository;
//import com.internship.jobportal.service.ApplicationService;
//import com.internship.jobportal.service.JobPostService;
//import com.internship.jobportal.service.ResumeService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class ApplicationServiceImpl implements ApplicationService {
//    private final ApplicationRepository applicationRepository;
//    private final JobPostService jobPostService;
//    private final ResumeService resumeService;
//    private final StatusRepository statusRepository;
//    private final JobPostRepository jobPostRepository;
//    private final ResumeRepository resumeRepository;
//    private final ApplicationMapper applicationMapper;
//
//    public ResponseTemplate<ApplicationResponse> findResume(long id){
//        var find = from(
//                applicationRepository
//                        .findById(id)
//                        .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)))
//        );
//        return ResponseTemplate.<ApplicationResponse>builder()
//                .code(HttpStatus.FOUND.value())
//                .messages("Successfully found")
//                .data(find)
//                .build();
//    }
//
//    public ResponseTemplate<ApplicationResponse> findPost(long id){
//        var findPost = from(
//                applicationRepository
//                        .findById(id)
//                        .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)))
//        );
//        return ResponseTemplate.<ApplicationResponse>builder()
//                .code(HttpStatus.FOUND.value())
//                .messages("Successfully found")
//                .data(findPost)
//                .build();
//    }
//
//
//    private ApplicationResponse from(Application application){
//        StatusDto getStatus = applicationMapper.toDto(application.getStatus());
//        return new ApplicationResponse(
//                application.getId(),
//                application.getJobPost(),
//                application.getResume(),
//                getStatus
//        );
//    }
//    @Override
//    public ResponseTemplate<ApplicationResponse> createApplication (ApplicationRequest request) {
//        JobPost jobPost = jobPostRepository.getReferenceById(request.getJobPostId().getId());
//        Resume resume = resumeRepository.getReferenceById(request.getResumeId().getId());
//        Status status = statusRepository.getReferenceById(request.getStatusDto().getId());
//
//        Application application = new Application();
//
//        application.setResume(resume);
//        application.setJobPost(jobPost);
//        application.setStatus(status);
//
//
//        applicationRepository.save(application);
//
//        ApplicationResponse applicationResponse  = new ApplicationResponse();
//
//        applicationResponse.setJobPostId(request.getJobPostId());
//        applicationResponse.setResumeId(request.getResumeId());
//        applicationResponse.setStatusDto(request.getStatusDto());
//
//
//        return ResponseTemplate.<ApplicationResponse>builder()
//                .code(HttpStatus.CREATED.value())
//                .messages("Created Successfully")
//                .data(applicationResponse)
//                .build();
//    }
//    @Override
//    public ApplicationDto getApplicationById(Long id) {
//        Application application = applicationRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Application not found with id: %s".formatted(id)
//                ));
//        return new ApplicationDto(application.getId(),application.getResume().getId(),application.getJobPost().getId());
//    }
//
//}
