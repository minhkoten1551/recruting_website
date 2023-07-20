package com.internship.jobportal.service;

import com.internship.jobportal.dto.candidate.ResumeDto;
import java.io.IOException;
import java.util.List;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
public interface ResumeService {

    List<ResumeDto> getResumes(int page, int size);

    ResumeDto getResumeById(Long id);

    List<ResumeDto> getResumesByCandidateId(Long id, int page, int size);

    Resource getResumeAsResource(Long id);

    ResumeDto saveResume(MultipartFile file) throws IOException;

    boolean deleteResumeById(Long id);

    ResumeDto getId(Long resumeId);
}
