package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.application.ApplicationRequest;
import com.internship.jobportal.dto.application.ApplicationResponse;
import com.internship.jobportal.model.cv.Application;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {
    ApplicationMapper INSTANCE = Mappers.getMapper(ApplicationMapper.class);

    ApplicationRequest applicationToRequest(Application application);
    ApplicationResponse applicationToResponse(Application application);

    List<ApplicationResponse> applicationToResponseList(List<Application> applicationList);
}
