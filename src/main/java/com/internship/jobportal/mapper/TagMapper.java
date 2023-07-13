package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.model.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TagMapper {

    TagMapper INSTANCE = Mappers.getMapper(TagMapper.class);

    TagDto toTagDto(Tag tag);

    Tag toTagEntity(TagDto tagDto);
}
