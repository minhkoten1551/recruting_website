package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.question.MeetingQuestionDto;
import com.internship.jobportal.dto.question.QuestionDto;
import com.internship.jobportal.model.meeting.MeetingQuestion;
import com.internship.jobportal.model.meeting.Question;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface QuestionMapper {
    @Named("toQuestion")
    Question toQuestion(QuestionDto request);
    QuestionDto toQuestionDto(Question question);
    MeetingQuestionDto toMeetingQuestion(MeetingQuestion question);
    @Mapping(source = "question", target = "question", qualifiedByName = "toQuestion")
    MeetingQuestion toMeetingQuestion(MeetingQuestionDto meetingQuestion);
}
