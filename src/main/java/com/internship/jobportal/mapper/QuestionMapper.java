package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.question.QuestionDto;
import com.internship.jobportal.model.meeting.Question;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QuestionMapper {
    Question toQuestion(QuestionDto request);
    @InheritInverseConfiguration
    QuestionDto toQuestionDto(Question question);

}
