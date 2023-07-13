package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.model.post.JobPost;
import java.util.List;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    uses = {UserMapper.class, TagMapper.class, OfficeLocationMapper.class})
public interface JobPostMapper {

    JobPostMapper INSTANCE = Mappers.getMapper(JobPostMapper.class);

    JobPost toJobPostEntity(JobPostRequest requestDto);

    JobPostRequest toJobPostToRequest(JobPost jobPost);

    JobPostResponse toJobPostToResponse(JobPost jobPost);

    List<JobPostResponse> toJobPostToResponseList(List<JobPost> jobPostList);
}
