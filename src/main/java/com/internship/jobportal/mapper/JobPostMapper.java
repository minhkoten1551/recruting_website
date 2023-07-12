package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.model.Tag;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface JobPostMapper {

    JobPostMapper INSTANCE = Mappers.getMapper(JobPostMapper.class);

    JobPost toJobPostEntity(JobPostRequest requestDto);

    JobPostRequest toJobPostToRequestDto(JobPost jobPost);

    JobPostResponse jobPostToResponseDto(JobPost jobPost);

    OfficeLocationDto toOfficeLocationDto(OfficeLocation officeLocation);

    List<JobPostResponse> jobPostToResponseDtoList(List<JobPost> jobPostList);

    OfficeLocation toOfficeLocationEntity(OfficeLocationDto officeLocationDto);

    UserDto toUserDto(User user);

    TagDto toTagDto(Tag tag);
}
