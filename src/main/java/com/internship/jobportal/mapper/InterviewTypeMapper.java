package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.InterviewTypeDto;
import com.internship.jobportal.model.meeting.InterviewType;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InterviewTypeMapper {
    InterviewTypeDto toTypeDto(InterviewType interviewType);
    InterviewType toInterviewType(InterviewTypeDto interviewTypeDto);

}
