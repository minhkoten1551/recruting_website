package com.internship.jobportal.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class UniqueFileNameGenerator {
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public static String generateUniqueFileName(String originalFileName) {
        String uniqueId = UUID.randomUUID().toString();
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);
        String fileExtension = getFileExtension(originalFileName);
        return uniqueId + "_" + timestamp + fileExtension;
    }

    public static String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf(".");
        if (dotIndex != -1) {
            return fileName.substring(dotIndex);
        }
        return "";
    }

    public static String getOriginalFileName(String uniqueFileName) {
        int underscoreIndex = uniqueFileName.indexOf("_");
        if (underscoreIndex != -1) {
            return uniqueFileName.substring(underscoreIndex + 1);
        }
        return uniqueFileName;
    }
}
