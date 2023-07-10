package com.intership.jobportal.mapper;

import com.intership.jobportal.dto.TagDto;
import com.intership.jobportal.model.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TagMapper {

    TagMapper INSTANCE = Mappers.getMapper(TagMapper.class);

    TagDto toTagDto(Tag tag);

    Tag toTagEntity(TagDto tagDto);
}
