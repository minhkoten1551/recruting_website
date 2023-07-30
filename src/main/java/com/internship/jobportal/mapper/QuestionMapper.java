package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.QuestionDto;
import com.internship.jobportal.dto.meeting.QuestionRequest;
import com.internship.jobportal.dto.meeting.QuestionResponse;
import com.internship.jobportal.model.meeting.Question;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface QuestionMapper {
    Question toQuestionEntity(QuestionRequest request);

    QuestionMapper INSTANCE = Mappers.getMapper(QuestionMapper.class);

    Question toQuestionEntity(QuestionDto questionDto);

    QuestionResponse questionToResponse(Question question);

    QuestionDto toQuestionDto(Question question);

}
