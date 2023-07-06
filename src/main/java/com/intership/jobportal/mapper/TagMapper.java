package com.intership.jobportal.mapper;

import com.intership.jobportal.dto.TagDto;
import com.intership.jobportal.model.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TagMapper {
    TagMapper INSTANCE = Mappers.getMapper(TagMapper.class);

    TagDto toDto(Tag tag);
    Tag toEntity(TagDto tagDto);
}
