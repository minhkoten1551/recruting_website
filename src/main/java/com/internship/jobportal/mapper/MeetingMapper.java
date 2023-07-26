package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.meeting.Meeting;
import java.util.List;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring"
//    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
//    uses = {OfficeLocationMapper.class, UserMapper.class, StatusMapper.class, InterviewTypeMapper.class}
)
public interface MeetingMapper {
    MeetingMapper INSTANCE = Mappers.getMapper(MeetingMapper.class);

//    @Mapping(target = "officeLocation", ignore = true)
//    @Mapping(target = "interviewer", ignore = true)
//    @Mapping(target = "candidate", ignore = true)
//    @Mapping(target = "assignedBy", ignore = true)
//    @Mapping(target = "status", ignore = true)
//    @Mapping(target = "type", ignore = true)
    Meeting toMeetingEntity(MeetingRequest requestDto);

    MeetingRequest meetingToRequest(Meeting meeting);

    List<MeetingResponse> meetingToResponseList(List<Meeting> meetingList);
}
