package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.model.cv.Application;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {

    ApplicationMapper INSTANCE = Mappers.getMapper(ApplicationMapper.class);

    ApplicationRequest applicationToRequest(Application application);

    @Mapping(target = "jobPostId", ignore = true)
    @Mapping(target = "candidateId", ignore = true)
    @Mapping(target = "resumeUrl", ignore = true)
    ApplicationResponse applicationToResponse(Application application);
    Application requestToApplication(ApplicationRequest applicationRequest);
    List<ApplicationResponse> applicationToResponseList(List<Application> applicationList);
}
