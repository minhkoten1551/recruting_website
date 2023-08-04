package com.internship.jobportal.service;

import com.internship.jobportal.exception.ServiceException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface CloudinaryService {

	/**
	 * Uploads image to Cloudinary (image CDN service)
	 *
	 * @param imageFile  image file
	 * @param folderName folder name in which the image will be uploaded in Cloudinary
	 * @return public id of the uploaded image
	 * @throws ServiceException if an error occurs while uploading the image
	 */
	String uploadImage(MultipartFile imageFile, String folderName);

	/**
	 * Generates an image URL with image transformation (resize, crop, quality, etc.)
	 *
	 * @param publicId public id of the image
	 * @param width    width of the image
	 * @param height   height of the image
	 * @return transformed image URL
	 * @throws ServiceException if an error occurs while generating the image URL
	 */
	String getTransformedImageUrl(String publicId, int width, int height);

	/**
	 * Deletes image from Cloudinary (image CDN service)
	 *
	 * @param publicId public id of the image
	 * @throws ServiceException if an error occurs while deleting the image
	 */
	void deleteImage(String publicId);
}
