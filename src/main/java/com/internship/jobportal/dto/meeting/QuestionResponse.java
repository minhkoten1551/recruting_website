package com.internship.jobportal.dto.meeting;

import com.internship.jobportal.model.contanst.Category;
import com.internship.jobportal.model.contanst.Difficulty;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionResponse {
    private Long id;
    private String question;

    private Category category;

    private Difficulty difficulty;
    private LocalDate createDate;
    private LocalDate updateDate;
}
