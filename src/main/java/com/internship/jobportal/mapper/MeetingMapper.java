package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.meeting.Meeting;

import java.util.List;
import java.util.Set;

import jdk.jfr.Name;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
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
    @Mapping(target = "assignedBy", ignore = true)
    Meeting toMeetingEntity(MeetingRequest requestDto);

    @Mapping(target = "candidate", qualifiedByName = "toProfileEmail")
    @Mapping(target = "assignedBy", qualifiedByName = "toProfileEmail")
    @Mapping(target = "interviewer", qualifiedByName = "toProfileEmail")
    @Named("toMeetingResponse")
    MeetingResponse meetingToResponse(Meeting meeting);

    @IterableMapping(elementTargetType = MeetingResponse.class, qualifiedByName = "toMeetingResponse")
    List<MeetingResponse> meetingToResponseList(List<Meeting> meetingList);
}
