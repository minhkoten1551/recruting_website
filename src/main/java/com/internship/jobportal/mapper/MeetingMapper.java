package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.meeting.Meeting;

import java.util.List;

import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    uses = {OfficeLocationMapper.class, UserMapper.class, RoleMapper.class, ApplicationMapper.class}
)
public interface MeetingMapper {
    MeetingMapper INSTANCE = Mappers.getMapper(MeetingMapper.class);

    @Mapping(target = "officeLocation", ignore = true)
    @Mapping(target = "interviewer", ignore = true)
    @Mapping(target = "candidate", ignore = true)
    @Mapping(target = "recruiter", ignore = true)
    Meeting toMeetingEntity(MeetingRequest request);

    @Mapping(target = "candidate", qualifiedByName = "toProfileEmail")
    @Mapping(target = "recruiter", qualifiedByName = "toProfileEmail")
    @Mapping(target = "interviewer", qualifiedByName = "toProfileEmail")
    @Named("toMeetingResponse")
    MeetingResponse meetingToResponse(Meeting meeting);

    @IterableMapping(elementTargetType = MeetingResponse.class, qualifiedByName = "toMeetingResponse")
    List<MeetingResponse> meetingToResponseList(List<Meeting> meetingList);
}
