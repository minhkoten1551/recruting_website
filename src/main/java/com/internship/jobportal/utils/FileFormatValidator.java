package com.internship.jobportal.utils;

import java.util.Arrays;
import java.util.List;

public class FileFormatValidator {

	private static final List<String> SUPPORTED_RESUME_FORMATS = Arrays.asList("pdf");
	private static final List<String> SUPPORTED_IMAGE_FORMATS = Arrays.asList(
		"jpeg", "jpg", "png"
	);

	public static boolean isSupportedResumeFormat(String fileExtension) {
		return SUPPORTED_RESUME_FORMATS.contains(fileExtension.toLowerCase());
	}

	public static boolean isSupportedImageFormat(String fileExtension) {
		return SUPPORTED_IMAGE_FORMATS.contains(fileExtension.toLowerCase());
	}
}
