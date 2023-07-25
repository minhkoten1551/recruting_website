package com.internship.jobportal.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import java.io.InputStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class FirebaseConfig {

	@Value("${firebase.private-key-path}")
	private String firebasePrivateKeyPath;

	@Bean
	public Storage firebaseStorage() throws IOException {
		ClassPathResource classPathResource = new ClassPathResource(firebasePrivateKeyPath);
		InputStream inputStream = classPathResource.getInputStream();

		StorageOptions options = StorageOptions.newBuilder()
			.setCredentials(GoogleCredentials.fromStream(inputStream))
			.build();
		return options.getService();
	}
}