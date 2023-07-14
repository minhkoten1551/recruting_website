package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.model.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

<<<<<<< HEAD
@Mapper
public interface TagMapper {
    TagMapper INSTANCE = Mappers.getMapper(TagMapper.class);

    TagDto toDto(Tag tag);
    Tag toEntity(TagDto tagDto);
=======
@Mapper(componentModel = "spring")
public interface TagMapper {

    TagMapper INSTANCE = Mappers.getMapper(TagMapper.class);

    TagDto toTagDto(Tag tag);

    Tag toTagEntity(TagDto tagDto);
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
}
