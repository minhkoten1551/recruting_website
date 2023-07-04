package com.intership.jobportal.mapper;

import com.intership.jobportal.dto.JobPostDto;
import com.intership.jobportal.dto.TagDto;
import com.intership.jobportal.model.JobPost;
import com.intership.jobportal.model.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface JobPostMapper {
    JobPostMapper INSTANCE = Mappers.getMapper(JobPostMapper.class);

//    @Mapping(source = "jobPost.", target = "tags")
    JobPostDto jobPostToDto(JobPost jobPost);

    @Named("mapTags")
    default List<TagDto> mapTags(List<Tag> tags) {
        return tags.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    TagDto toDto(Tag tag);

}
