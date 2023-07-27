package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.model.cv.Application;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {

    ApplicationMapper INSTANCE = Mappers.getMapper(ApplicationMapper.class);

    ApplicationRequest applicationToRequest(Application application);
    ApplicationResponse applicationToResponse(Application application);

    List<ApplicationResponse> applicationToResponseList(List<Application> applicationList);

}
