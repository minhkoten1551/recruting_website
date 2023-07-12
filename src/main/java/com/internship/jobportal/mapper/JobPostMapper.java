package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.post.JobPostRequestDto;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.post.JobPostResponseDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.model.Account;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.model.Tag;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface JobPostMapper {

    JobPostMapper INSTANCE = Mappers.getMapper(JobPostMapper.class);

    JobPost toJobPostEntity(JobPostRequestDto requestDto);

    JobPostRequestDto toJobPostToRequestDto(JobPost jobPost);

    JobPostResponseDto jobPostToResponseDto(JobPost jobPost);

    OfficeLocationDto toOfficeLocationDto(OfficeLocation officeLocation);

    List<JobPostResponseDto> jobPostToResponseDtoList(List<JobPost> jobPostList);

    OfficeLocation toOfficeLocationEntity(OfficeLocationDto officeLocationDto);

    AccountDto toAccountDto(Account accountDto);

    TagDto toTagDto(Tag tag);
}
