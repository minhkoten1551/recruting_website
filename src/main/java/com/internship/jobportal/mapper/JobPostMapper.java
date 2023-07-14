package com.internship.jobportal.mapper;

<<<<<<< HEAD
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
=======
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
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
public interface JobPostMapper {

    JobPostMapper INSTANCE = Mappers.getMapper(JobPostMapper.class);

<<<<<<< HEAD
    JobPost toJobPostEntity(JobPostRequestDto requestDto);

    JobPostRequestDto jobPostToRequestDto(JobPost jobPost);

    JobPostResponseDto jobPostToResponseDto(JobPost jobPost);

    List<JobPostResponseDto> jobPostToResponseDtoList(List<JobPost> jobPostList);

    OfficeLocationDto toDto(OfficeLocation officeLocation);

    OfficeLocation toOfficeLocationEntity(OfficeLocationDto officeLocationDto);

    UserDto toDto(User user);

    TagDto toDto(Tag tag);
=======
    JobPost toJobPostEntity(JobPostRequest requestDto);

    JobPostRequest toJobPostToRequest(JobPost jobPost);

    JobPostResponse toJobPostToResponse(JobPost jobPost);

    List<JobPostResponse> toJobPostToResponseList(List<JobPost> jobPostList);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
}
