package com.internship.jobportal.dto.candidate;

import lombok.*;

import java.time.LocalDate;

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

