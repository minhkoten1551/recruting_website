package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.model.cv.Application;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {

    ApplicationDto toDto(Application application);

    Application toEntity(ApplicationDto dto);

//    ApplicationMapper INSTANCE = Mappers.getMapper(ApplicationMapper.class);

//    static Application toEntity(ApplicationDto applicationDto, JobPostResponse jobPost, CVDto cv) {
//        Application application = new Application();
//        application.setJobPost(jobPost);
//        application.setCv(cv);
//        return application;
//    }
//    default ApplicationResponse toApplicationResponse(Application application) {
//        ApplicationResponse response = new ApplicationResponse();
//        response.setId(application.getId());
//        response.setJobPostId(application.getJobPost().getId());
//        response.setCvId(application.getCv().getId());
//        return response;
//    }

    //ApplicationResponse toApplicationResponse(Application application);
}