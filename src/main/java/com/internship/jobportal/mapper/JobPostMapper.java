package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.model.post.OfficeLocation;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface JobPostMapper {

    JobPostMapper INSTANCE = Mappers.getMapper(JobPostMapper.class);

    JobPost toJobPostEntity(JobPostRequestDto requestDto);

    JobPostRequestDto jobPostToRequestDto(JobPost jobPost);

    JobPostResponseDto jobPostToResponseDto(JobPost jobPost);

    List<JobPostResponseDto> jobPostToResponseDtoList(List<JobPost> jobPostList);

    OfficeLocationDto toDto(OfficeLocation officeLocation);

    OfficeLocation toOfficeLocationEntity(OfficeLocationDto officeLocationDto);

    UserDto toDto(User user);

    TagDto toDto(Tag tag);
}
