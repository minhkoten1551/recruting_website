package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.post.ApplicationStatusResponse;
import com.internship.jobportal.model.cv.Application;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ResumeMapper.class, JobPostMapper.class, UserMapper.class})
public interface ApplicationMapper {

    ApplicationMapper INSTANCE = Mappers.getMapper(ApplicationMapper.class);

    ApplicationRequest applicationToRequest(Application application);

    @Mapping(target = "jobPostId", ignore = true)
    @Mapping(target = "candidate", qualifiedByName = "toProfileEmail")
    ApplicationResponse applicationToResponse(Application application);

    @Mapping(target = "jobPostId", ignore = true)
    @Mapping(target = "resumeId", ignore = true)
    @Mapping(target = "candidateId", ignore = true)
    ApplicationStatusResponse applicationToStatusResponse(Application application);
    Application requestToApplication(ApplicationRequest applicationRequest);
    List<ApplicationResponse> applicationToResponseList(List<Application> applicationList);

    ApplicationDto toApplicationDto(Application application);
}
