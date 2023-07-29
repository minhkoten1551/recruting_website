package com.internship.jobportal.dto.meeting;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
public class QuestionDto {
    private Long id;
    private String question;
    private String category;
    private String difficulty;
}
