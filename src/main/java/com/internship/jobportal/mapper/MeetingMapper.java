package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.MeetingTime;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.meeting.Meeting;

import java.util.Set;

import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    uses = {OfficeLocationMapper.class, UserMapper.class, RoleMapper.class, ApplicationMapper.class}
)
public interface MeetingMapper {

    @Mapping(target = "officeLocation", ignore = true)
    @Mapping(target = "interviewer", ignore = true)
    @Mapping(target = "candidate", ignore = true)
    @Mapping(target = "recruiter", ignore = true)
    @Mapping(source = "meetingTime.date", target = "date")
    @Mapping(source = "meetingTime.startHour", target = "startHour")
    @Mapping(source = "meetingTime.endHour", target = "endHour")
    Meeting toMeetingEntity(MeetingRequest request);

    @Mapping(target = "recruiter", qualifiedByName = "toProfileEmail")
    @Mapping(target = "interviewer", qualifiedByName = "toProfileEmail")
    @Mapping(target = "meetingTime", expression = "java(collectMeetingTime(meeting))")
    @Named("toMeetingResponse")
    MeetingResponse meetingToResponse(Meeting meeting);

    @IterableMapping(elementTargetType = MeetingResponse.class, qualifiedByName = "toMeetingResponse")
    Set<MeetingResponse> meetingToResponses(Set<Meeting> meetingList);

    default MeetingTime collectMeetingTime(Meeting meeting) {
        return new MeetingTime(meeting.getDate(), meeting.getStartHour(), meeting.getEndHour());
    }
}
