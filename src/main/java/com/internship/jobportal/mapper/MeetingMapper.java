package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.model.meeting.Meeting;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface MeetingMapper {
    MeetingMapper INSTANCE = Mappers.getMapper(MeetingMapper.class);

    MeetingRequest meetingToRequest(Meeting meeting);

    MeetingResponse meetingToResponse(Meeting meeting);

    List<MeetingResponse> meetingToResponseList(List<Meeting> meetingList);
}
