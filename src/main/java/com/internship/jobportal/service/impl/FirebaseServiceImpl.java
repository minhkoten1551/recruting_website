package com.internship.jobportal.service.impl;

import static com.internship.jobportal.utils.UniqueFileNameGenerator.generateUniqueFileName;
import static com.internship.jobportal.utils.UniqueFileNameGenerator.getFileExtension;

import com.google.cloud.storage.Blob;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.Storage.CopyRequest;
import com.google.cloud.storage.StorageException;
import com.google.cloud.storage.StorageOptions;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.service.FirebaseService;
import com.internship.jobportal.utils.FileNameAwareByteArrayResource;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FirebaseServiceImpl implements FirebaseService {

	private final Storage firebaseStorage;
	private final String bucketName;

	public FirebaseServiceImpl(Storage firebaseStorage,
		@Value("${firebase.bucket-name}") String bucketName) {
		this.firebaseStorage = firebaseStorage;
		this.bucketName = bucketName;
	}

	/**
	 * This method is used to get the file from Firebase Storage as a Resource
	 *
	 * @param filePath path of the file in Firebase Storage
	 * @param fileName file name
	 * @return path of the uploaded file
	 * @throws ResourceNotFoundException if the file is not found in Firebase Storage
	 */
	public Resource getFileAsResource(String filePath, String fileName) {
		BlobId blobId = BlobId.of(bucketName, filePath);
		BlobInfo blob = firebaseStorage.get(blobId);

		if (blob == null) {
			throw new ResourceNotFoundException("File not found in cloud for path: " + filePath);
		}

		byte[] fileContent = firebaseStorage.readAllBytes(blobId);

		return new FileNameAwareByteArrayResource(
			fileContent,
			fileName
		);
	}

	/**
	 * This method is used to upload a file to Firebase Storage
	 *
	 * @param file     file to be uploaded
	 * @param filePath path of the file in Firebase Storage
	 * @throws RuntimeException if an error occurs while uploading the file
	 */
	public void uploadFile(MultipartFile file, String filePath) {
		BlobId blobId = BlobId.of(bucketName, filePath);
		BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
		try {
			firebaseStorage.create(blobInfo, file.getBytes());
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * This method is used to generate a download URL for a file in Firebase Storage, with an expiration time
	 *
	 * @param filePath path of the file in Firebase Storage
	 * @throws RuntimeException if an error occurs while uploading the file
	 */
	public String generateDownloadUrl(String filePath) {
		BlobId blobId = BlobId.of(bucketName, filePath);
		Blob blob = firebaseStorage.get(blobId);

		if (blob == null) {
			throw new ResourceNotFoundException("File not found in cloud for path: " + filePath);
		}

		long expirationTimeMillis =
			System.currentTimeMillis() + (7 * 24 * 60 * 60 * 1000); // 1 week
		return blob.signUrl(expirationTimeMillis, TimeUnit.MILLISECONDS).toString();
	}

	/**
	 * This method is used to copy a file to a new location in Firebase Storage
	 *
	 * @param filePath          path of the file in Firebase Storage
	 * @param destinationFolder destination folder in Firebase Storage
	 * @return path of the copied file (including the new file name)
	 */
	@Override
	public String copyFileToNewLocation(String filePath, String destinationFolder) {
		String newFilePath = destinationFolder + generateUniqueFileName(getFileExtension(filePath));
		BlobId sourceBlobId = BlobId.of(bucketName, filePath);
		BlobId copiedBlobId = BlobId.of(bucketName, newFilePath);

		CopyRequest copyRequest = CopyRequest.newBuilder()
			.setSource(sourceBlobId)
			.setTarget(copiedBlobId)
			.build();

		firebaseStorage.copy(copyRequest);

		return newFilePath;
	}

	public String generateViewUrl(String filePath) {
		Blob blob = firebaseStorage.get(bucketName, filePath);
		return blob.getMediaLink();
	}

	/**
	 * This method is used to delete a file from Firebase Storage
	 *
	 * @param filePath path of the file in Firebase Storage
	 *
	 * @throws ResourceNotFoundException if the file is not found in Firebase Storage
	 */
	public void deleteFile(String filePath) {
		BlobId blobId = BlobId.of(bucketName, filePath);
		try {
			firebaseStorage.delete(blobId);
		} catch (StorageException e) {
			throw new ResourceNotFoundException("File not found in cloud for path: " + filePath);
		}
	}
}
