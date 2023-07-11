package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.model.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TagMapper {
    TagMapper INSTANCE = Mappers.getMapper(TagMapper.class);

    TagDto toDto(Tag tag);
    Tag toEntity(TagDto tagDto);
}
