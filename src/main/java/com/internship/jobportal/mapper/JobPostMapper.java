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

//import com.internship.jobportal.model.post.JobPostEs;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(
<<<<<<< HEAD
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    uses = {UserMapper.class, TagMapper.class, OfficeLocationMapper.class})
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
	componentModel = "spring",
	injectionStrategy = InjectionStrategy.CONSTRUCTOR,
	uses = {UserMapper.class, TagMapper.class, OfficeLocationMapper.class})
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
public interface JobPostMapper {

	JobPostMapper INSTANCE = Mappers.getMapper(JobPostMapper.class);

<<<<<<< HEAD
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
=======
	JobPost toJobPostEntity(JobPostRequest requestDto);
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef

	JobPostRequest toJobPostToRequest(JobPost jobPost);

	JobPostResponse toJobPostToResponse(JobPost jobPost);

<<<<<<< HEAD
    List<JobPostResponse> toJobPostToResponseList(List<JobPost> jobPostList);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
	List<JobPostResponse> toJobPostToResponseList(List<JobPost> jobPostList);
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
}


//package com.internship.jobportal.mapper;
//
//import com.internship.jobportal.dto.post.JobPostRequest;
//import com.internship.jobportal.dto.post.JobPostResponse;
//import com.internship.jobportal.model.post.JobPost;
////import com.internship.jobportal.model.post.JobPostEs;
//import java.util.List;
//import org.mapstruct.InjectionStrategy;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import org.mapstruct.factory.Mappers;
//
//@Mapper(
//	componentModel = "spring",
//	injectionStrategy = InjectionStrategy.CONSTRUCTOR,
//	uses = {UserMapper.class, TagMapper.class, OfficeLocationMapper.class}
//)
//public interface JobPostMapper {
//
//	JobPostMapper INSTANCE = Mappers.getMapper(JobPostMapper.class);
//
//	@Mapping(target = "officeLocation", ignore = true)
//	@Mapping(target = "tags", ignore = true)
//	@Mapping(target = "iconImage", ignore = true)
//	JobPost toJobPostEntity(JobPostRequest requestDto);
//
//	JobPostRequest toJobPostToRequest(JobPost jobPost);
//
//	JobPostResponse toJobPostToResponse(JobPost jobPost);
//
////	@Mapping(target = "id", expression = "java(String.valueOf(jobPost.getId()))")
////	JobPostEs toJobPostEsEntity(JobPost jobPost);
////
////	@Mapping(target = "id", expression = "java(Long.parseLong(jobPostEs.getId()))")
////	JobPostResponse jobPostEsToResponse(JobPostEs jobPostEs);
//
//	List<JobPostResponse> toJobPostToResponseList(List<JobPost> jobPostList);
//}
