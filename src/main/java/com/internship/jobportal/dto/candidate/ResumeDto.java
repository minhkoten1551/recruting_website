package com.internship.jobportal.dto.candidate;

import java.time.LocalDate;

import lombok.*;
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResumeDto {

    private String fileName;
    private String fileUrl;
    private String viewUrl;
    private String fileFormat;
    private LocalDate uploadDate;
}

