package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.InterviewTypeDto;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.dto.meeting.StatusDto;
import com.internship.jobportal.model.meeting.InterviewType;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.Status;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {UserMapper.class, OfficeLocationMapper.class})
public interface MeetingMapper {

    MeetingRequest meetingToRequest(Meeting meeting);

    MeetingResponse meetingToResponse(Meeting meeting);

    List<MeetingResponse> meetingToResponseList(List<Meeting> meetingList);

    StatusDto toDto(Status status);

    Status toStatusEntity(StatusDto statusDto);

    InterviewTypeDto toDto(InterviewType interviewType);

    InterviewType toTypeEntity(InterviewTypeDto interviewTypeDto);
}
