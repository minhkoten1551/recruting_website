package com.internship.jobportal.service;

import com.internship.jobportal.exception.ResourceNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface FirebaseService {

	/**
	 * This method is used to get the file from Firebase Storage as a Resource
	 *
	 * @param filePath path of the file in Firebase Storage
	 * @param fileName file name
	 * @return path of the uploaded file
	 * @throws ResourceNotFoundException if the file is not found in Firebase Storage
	 */
	Resource getFileAsResource(String filePath, String fileName);

	/**
	 * This method is used to upload a file to Firebase Storage
	 *
	 * @param file     file to be uploaded
	 * @param filePath path of the file in Firebase Storage
	 * @throws RuntimeException if an error occurs while uploading the file
	 */
	void uploadFile(MultipartFile file, String filePath);

	/**
	 * This method is used to generate a download URL for a file in Firebase Storage, with an expiration time
	 *
	 * @param filePath path of the file in Firebase Storage
	 * @throws RuntimeException if an error occurs while uploading the file
	 */
	String generateDownloadUrl(String filePath);

	/**
	 * This method is used to copy a file to a new location in Firebase Storage
	 *
	 * @param filePath          path of the file in Firebase Storage
	 * @param destinationFolder destination folder in Firebase Storage
	 * @return path of the copied file (including the new file name)
	 */
	String copyFileToNewLocation(String filePath, String destinationFolder);

	/**
	 * This method is used to delete a file from Firebase Storage
	 *
	 * @param filePath path of the file in Firebase Storage
	 * @throws ResourceNotFoundException if the file is not found in Firebase Storage
	 */
	void deleteFile(String filePath);
}
