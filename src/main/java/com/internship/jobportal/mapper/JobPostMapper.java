package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.post.JobPostRequest;
import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.model.post.JobPost;
import java.util.List;

//import com.internship.jobportal.model.post.JobPostEs;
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
