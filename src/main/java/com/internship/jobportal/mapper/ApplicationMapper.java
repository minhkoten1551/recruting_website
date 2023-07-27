package com.internship.jobportal.mapper;

import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.meeting.Status;
import java.util.List;
import com.internship.jobportal.dto.StatusDto;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface ApplicationMapper {

    ApplicationMapper INSTANCE = Mappers.getMapper(ApplicationMapper.class);

    ApplicationRequest applicationToRequest(Application application);
    ApplicationResponse applicationToResponse(Application application);

    List<ApplicationResponse> applicationToResponseList(List<Application> applicationList);

    StatusDto toDto(Status status);
}
