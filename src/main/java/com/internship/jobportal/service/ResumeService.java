package com.internship.jobportal.service;

import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.resume.ResumeDto;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import java.util.List;

import com.internship.jobportal.exception.FileFormatException;
import com.internship.jobportal.exception.FileSizeLimitExceededException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.model.User;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {
	/**
	 * This method is used to get all the resumes
	 *
	 * @param page The page number
	 * @param size The page size
	 * @return A ResponseTemplate containing the resume details
	 */
	PaginatedResponseTemplate<List<ResumeDto>> getResumes(int page, int size);
	/**
	 * This method is used to get the details of a resume
	 *
	 * @param id         The id of the resume to be updated
	 * @return A ResponseTemplate containing the resume details
	 * @throws ResourceNotFoundException     If the resume is not found
	 */
	ResponseTemplate<ResumeDto> getResumeById(Long id);
	/**
	 * This method is used to get all the resumes of a candidate
	 *
	 * @param id         The id of the resume to be updated
	 * @return A ResponseTemplate containing the resume details
	 * @throws ResourceNotFoundException     If the resume is not found
	 */
	PaginatedResponseTemplate<List<ResumeDto>> getResumesByCandidateId(Long id, int page, int size);
	/**
	 * This method is used to get the content of a resume from Firebase Cloud Storage
	 * @param id: The id of the resume
	 * @return A Resource containing the resume content
	 * @throws ResourceNotFoundException If the resume with the given id is not found
	 */
	Resource getResumeAsResource(Long id);
	/**
	 * This method is used to uploads a resume to Firebase Cloud Storage and saves the resume
	 * for a specific candidate
	 *
	 * @param file       The resume file
	 * @param resumeName The name of the resume
	 * @param candidate who saves the resume
	 * @return A ResponseTemplate containing the resume details
	 * @throws FileSizeLimitExceededException If the file size exceeds the limit
	 * @throws FileFormatException           If the file format is not supported
	 * @throws ResourceNotFoundException     If the current user is not found
	 */
	ResponseTemplate<ResumeDto> saveResume(MultipartFile file, String resumeName, User candidate);
	/**
	 * This method is used to update a resume in Firebase Cloud Storage and the database
	 *
	 * @param id         The id of the resume to be updated
	 * @param file       The resume file
	 * @param resumeName The name of the resume
	 * @return A ResponseTemplate containing the resume details
	 * @throws FileSizeLimitExceededException If the file size exceeds the limit
	 * @throws FileFormatException           If the file format is not supported
	 * @throws ResourceNotFoundException     If the resume is not found
	 */
	ResponseTemplate<ResumeDto> updateResume(Long id, MultipartFile file, String resumeName);
	/**
	 * This method is used to delete a resume from Firebase Cloud Storage and the database
	 * @param id: The id of the resume
	 * @return A boolean indicating whether the resume was deleted successfully
	 * @throws ResourceNotFoundException If the resume with the given id is not found
	 */
	boolean deleteResumeById(Long id);

	ResponseTemplate<ResumeDto> softDeleteResumeById(Long id);

	ResumeDto getId(Long resumeId);
}
