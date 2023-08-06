package com.internship.jobportal.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.resume.ResumeDto;
import com.internship.jobportal.exception.FileFormatException;
import com.internship.jobportal.exception.FileSizeLimitExceededException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.ResumeMapper;
import com.internship.jobportal.mapper.ResumeMapperImpl;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.service.FirebaseService;
import com.internship.jobportal.utils.FileFormatValidator;
import java.time.LocalDateTime;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.multipart.MultipartFile;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ResumeServiceImplTest {

	@Mock
	private ResumeRepository resumeRepository;

	@Mock
	private FirebaseService firebaseService;

	@Spy
	private ResumeMapper resumeMapper = new ResumeMapperImpl();

	@InjectMocks
	private ResumeServiceImpl resumeService;

	@BeforeEach
	void setUp() {
//		Authentication authentication = mock(Authentication.class);
//		UserDetails userDetails = mock(UserDetails.class);
//		when(authentication.getPrincipal()).thenReturn(userDetails);
//		when(userDetails.getUsername()).thenReturn("username");
//		SecurityContextHolder.getContext().setAuthentication(authentication);
	}

	@Test
	void testSaveResume() throws FileSizeLimitExceededException, FileFormatException {
		// Given
		User candidate = new User();
		candidate.setId(1L);
		MultipartFile file = new MockMultipartFile("test.pdf", new byte[1024 * 1024 ]);
		String resumeName = "Test Resume";

		doNothing().when(firebaseService).uploadFile(any(MultipartFile.class), anyString());
//		when(firebaseService.generateDownloadUrl(anyString())).thenReturn("downloadUrl");
		when(firebaseService.generateDownloadUrl("firebaseFilePath"))
			.thenReturn("downloadUrl");
		when(resumeRepository.save(any(Resume.class))).thenAnswer(invocation -> {
			Resume resume = invocation.getArgument(0);
			resume.setId(1L);
			resume.setResumeName("Test Resume");
			resume.setFilePath("firebaseFilePath");
			return resume;
		});


		// When
		ResponseTemplate<ResumeDto> result = resumeService.saveResume(file, resumeName, candidate);

		// Then
		assertNotNull(result);
		assertEquals(HttpStatus.CREATED.value(), result.getCode());
		assertEquals("Resume uploaded successfully", result.getMessages());
		assertNotNull(result.getData());
		assertEquals("Test Resume", result.getData().getResumeName());
		assertEquals("downloadUrl", result.getData().getViewUrl());

		// Verify that the resume is saved in the repository
		ArgumentCaptor<Resume> resumeCaptor = ArgumentCaptor.forClass(Resume.class);
		verify(resumeRepository).save(resumeCaptor.capture());
		Resume savedResume = resumeCaptor.getValue();
		assertNotNull(savedResume);
		assertEquals("Test Resume", savedResume.getResumeName());
		assertEquals("test.pdf", savedResume.getFileName());
		assertEquals("firebaseFilePath", savedResume.getFilePath());
		assertEquals("pdf", savedResume.getFileFormat());
		assertEquals(candidate.getId(), savedResume.getCandidateProfileId());
	}

	@Test
	void testSaveResumeFileSizeExceeded() {
		// Given
		User candidate = new User();
		candidate.setId(1L);
		MultipartFile file = new MockMultipartFile("test.pdf", new byte[12 * 1024 * 1024]);
		String resumeName = "Test Resume";


		// When, Then
		assertThrows(FileSizeLimitExceededException.class, () -> resumeService.saveResume(file, resumeName, candidate));
		verify(resumeRepository, never()).save(any(Resume.class));
	}

	@Test
	void testSaveResumeUnsupportedFormat() {
		// Given
		User candidate = new User();
		candidate.setId(1L);
		MultipartFile file = new MockMultipartFile("test.docx", new byte[1024]);
		String resumeName = "Test Resume";

		// When, Then
		assertThrows(FileFormatException.class, () -> resumeService.saveResume(file, resumeName, candidate));
		verify(resumeRepository, never()).save(any(Resume.class));
	}

	@Test
	void testUpdateResume() throws FileSizeLimitExceededException, FileFormatException {
		// Given
		Long resumeId = 1L;
		Resume existingResume = new Resume();
		existingResume.setId(resumeId);
		existingResume.setFileName("old_resume.pdf");
		existingResume.setFilePath("old_firebase_path");
		existingResume.setFileFormat("pdf");

		MultipartFile file = new MockMultipartFile("updated_resume.pdf", new byte[1024]);
		String resumeName = "Updated Resume";

		when(resumeRepository.findById(resumeId)).thenReturn(Optional.of(existingResume));
		doNothing().when(firebaseService).uploadFile(any(MultipartFile.class), anyString());
		when(firebaseService.generateDownloadUrl(existingResume.getFilePath()))
			.thenReturn("updated_firebaseDownloadUrl");
		when(resumeRepository.save(any(Resume.class))).thenReturn(existingResume);

		// When
		ResponseTemplate<ResumeDto> result = resumeService.updateResume(resumeId, file, resumeName);

		// Then
		assertNotNull(result);
		assertEquals(HttpStatus.OK.value(), result.getCode());
		assertEquals("Resume updated successfully", result.getMessages());
		assertNotNull(result.getData());
		assertEquals("Updated Resume", result.getData().getResumeName());

		// Verify that the resume is updated in the repository
		ArgumentCaptor<Resume> resumeCaptor = ArgumentCaptor.forClass(Resume.class);
		verify(resumeRepository).save(resumeCaptor.capture());
		Resume updatedResume = resumeCaptor.getValue();
		assertNotNull(updatedResume);
		assertEquals("Updated Resume", updatedResume.getResumeName());
		assertEquals("updated_resume.pdf", updatedResume.getFileName());
		assertNotEquals("old_firebase_path", updatedResume.getFilePath());
		assertEquals("pdf", updatedResume.getFileFormat());
	}

	@Test
	void testUpdateResumeFileSizeExceeded() {
		// Given
		Long resumeId = 1L;
		MultipartFile file = new MockMultipartFile("updated_resume.pdf", new byte[11 * 1024 * 1024]);
		String resumeName = "Updated Resume";
		when(resumeRepository.findById(resumeId)).thenReturn(Optional.of(new Resume()));
		// When, Then
		assertThrows(FileSizeLimitExceededException.class, () -> resumeService.updateResume(resumeId, file, resumeName));

		verify(resumeRepository, never()).save(any(Resume.class));
	}

	@Test
	void testUpdateResumeUnsupportedFormat() {
		// Given
		Long resumeId = 1L;
		MultipartFile file = new MockMultipartFile("updated_resume.docx", new byte[1024]);
		String resumeName = "Updated Resume";

		when(resumeRepository.findById(resumeId)).thenReturn(Optional.of(new Resume()));

		// When
		assertThrows(FileFormatException.class, () -> resumeService.updateResume(resumeId, file, resumeName));

		// Then
		verify(resumeRepository, never()).save(any(Resume.class));
	}


	@Test
	void testGetResumeByIdNotFound() {
		// Given
		Long nonExistingResumeId = -99L;
		when(resumeRepository.findById(nonExistingResumeId)).thenReturn(Optional.empty());

		// When, Then
		assertThrows(ResourceNotFoundException.class,
			() -> resumeService.deleteResumeById(nonExistingResumeId));
	}
}