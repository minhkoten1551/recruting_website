package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.meeting.Meeting;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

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
    Meeting toMeetingEntity(MeetingRequest request);

    MeetingResponse meetingToResponse(Meeting meeting);

    List<MeetingResponse> meetingToResponseList(List<Meeting> meetingList);
}
