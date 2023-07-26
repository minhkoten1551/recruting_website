package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.meeting.StatusDto;
import com.internship.jobportal.model.meeting.Status;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StatusMapper {
    StatusDto toStatusDto(Status status);
    Status toStatus(StatusDto statusDto);

}
