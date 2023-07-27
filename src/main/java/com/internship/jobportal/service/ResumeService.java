package com.internship.jobportal.service;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.candidate.ResumeDto;
import com.internship.jobportal.dto.PaginatedResponseTemplate;
import java.util.List;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {

	PaginatedResponseTemplate<List<ResumeDto>> getResumes(int page, int size);

	ResponseTemplate<ResumeDto> getResumeById(Long id);

	PaginatedResponseTemplate<List<ResumeDto>> getResumesByCandidateId(Long id, int page, int size);

	Resource getResumeAsResource(Long id);

	ResponseTemplate<ResumeDto> saveResume(MultipartFile file, String resumeName);

	ResponseTemplate<ResumeDto> updateResume(Long id, MultipartFile file, String resumeName);

	boolean deleteResumeById(Long id);

	ResumeDto getId(Long resumeId);
}
