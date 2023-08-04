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

	@Override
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

	@Override
	public void uploadFile(MultipartFile file, String filePath) {
		BlobId blobId = BlobId.of(bucketName, filePath);
		BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
		try {
			firebaseStorage.create(blobInfo, file.getBytes());
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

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

	@Override
	public void deleteFile(String filePath) {
		BlobId blobId = BlobId.of(bucketName, filePath);
		try {
			firebaseStorage.delete(blobId);
		} catch (StorageException e) {
			throw new ResourceNotFoundException("File not found in cloud for path: " + filePath);
		}
	}
}
