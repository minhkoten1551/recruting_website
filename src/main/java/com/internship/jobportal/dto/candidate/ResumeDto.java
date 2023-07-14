package com.internship.jobportal.dto.candidate;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

