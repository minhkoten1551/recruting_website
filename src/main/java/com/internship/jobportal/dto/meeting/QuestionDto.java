package com.internship.jobportal.dto.meeting;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.internship.jobportal.model.contanst.Category;
import com.internship.jobportal.model.contanst.Difficulty;
import com.internship.jobportal.validator.ValidEnum;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
public class QuestionDto {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    private String question;

    @ValidEnum(enumClass = Category.class)
    private Category category;

    @ValidEnum(enumClass = Difficulty.class)
    private Difficulty difficulty;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @JsonProperty(access =  JsonProperty.Access.READ_ONLY)
    private LocalDate updateDate;

    @JsonProperty(access =  JsonProperty.Access.READ_ONLY)
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate createDate;
}
