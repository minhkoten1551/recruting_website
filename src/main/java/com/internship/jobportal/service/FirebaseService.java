package com.internship.jobportal.service;

import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface FirebaseService {

	Resource getFileAsResource(String filePath, String fileName);

	void uploadFile(MultipartFile file, String folderPath);

	String generateDownloadUrl(String filePath);

	String copyFileToNewLocation(String filePath, String destinationFolder);

	String generateViewUrl(String filePath);

	void deleteFile(String filePath);
}
