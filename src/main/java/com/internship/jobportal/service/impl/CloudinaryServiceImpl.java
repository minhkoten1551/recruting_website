package com.internship.jobportal.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.internship.jobportal.exception.ServiceException;
import com.internship.jobportal.service.CloudinaryService;
import java.io.IOException;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class CloudinaryServiceImpl implements CloudinaryService {

	private final Cloudinary cloudinary;

	/**
	 * Uploads image to Cloudinary (image CDN service)
	 *
	 * @param imageFile  image file
	 * @param folderName folder name in which the image will be uploaded in Cloudinary
	 * @return public id of the uploaded image
	 * @throws ServiceException if an error occurs while uploading the image
	 */
	@Override
	public String uploadImage(MultipartFile imageFile, String folderName) {
		try {
			Map<?, ?> params = ObjectUtils.asMap(
				"folder", folderName
			);
			Map<?, ?> result = cloudinary.uploader().upload(imageFile.getBytes(), params);
			return result.get("public_id").toString();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Generates an image URL with image transformation (resize, crop, quality, etc.)
	 *
	 * @param publicId public id of the image
	 * @param width    width of the image
	 * @param height   height of the image
	 * @return transformed image URL
	 * @throws ServiceException if an error occurs while generating the image URL
	 */
	@Override
	public String getTransformedImageUrl(String publicId, int width, int height) {
		try {
			Transformation transformation = new Transformation()
				.width(width)
				.height(height)
				.crop("scale")
				.chain()
				.quality("auto:best")
				.chain()
				.fetchFormat("auto");

			return cloudinary.url()
				.transformation(transformation)
				.generate(publicId);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Deletes image from Cloudinary (image CDN service)
	 *
	 * @param publicId public id of the image
	 * @throws ServiceException if an error occurs while deleting the image
	 */
	@Override
	public void deleteImage(String publicId) {
		try {
			cloudinary.uploader().destroy(publicId, null);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
