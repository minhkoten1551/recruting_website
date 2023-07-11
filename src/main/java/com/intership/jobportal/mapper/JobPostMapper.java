package com.intership.jobportal.mapper;

import com.intership.jobportal.dto.AccountDto;
import com.intership.jobportal.dto.post.JobPostRequestDto;
import com.intership.jobportal.dto.post.JobPostResponseDto;
import com.intership.jobportal.dto.post.OfficeLocationDto;
import com.intership.jobportal.dto.TagDto;
import com.intership.jobportal.model.Account;
import com.intership.jobportal.model.post.JobPost;
import com.intership.jobportal.model.post.OfficeLocation;
import com.intership.jobportal.model.Tag;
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
