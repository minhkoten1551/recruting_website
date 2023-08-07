package com.internship.jobportal.dto.question;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.internship.jobportal.model.contanst.Category;
import com.internship.jobportal.model.contanst.Difficulty;
import com.internship.jobportal.validator.ValidEnum;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
public class QuestionDto {
//    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank
    private String question;
    @ValidEnum(
            enumClass = Difficulty.class,
            message = "Difficulty only accepts values ['EASY', 'MODERATE', 'HARD']"
    )
    @NotBlank
    private String difficulty;
    @ValidEnum(
            enumClass = Category.class,
            message = "Category only accepts values ['TECHNICAL', 'BEHAVIORAL', 'SITUATION']"
    )
    private String category;


    @JsonProperty(access =  JsonProperty.Access.READ_ONLY)
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate updateDate;

    @JsonProperty(access =  JsonProperty.Access.READ_ONLY)
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate createDate;
}
