package com.internship.jobportal.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface CloudinaryService {

	String uploadImage(MultipartFile imageFile, String folderName);

	String getTransformedImageUrl(String publicId, int width, int height);

	void deleteImage(String publicId);
}
