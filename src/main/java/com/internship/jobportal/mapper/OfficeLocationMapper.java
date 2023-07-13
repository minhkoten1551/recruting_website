package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.model.post.OfficeLocation;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OfficeLocationMapper {
    OfficeLocationMapper INSTANCE = Mappers.getMapper(OfficeLocationMapper.class);

    OfficeLocationDto toOfficeLocationDto(OfficeLocation officeLocation);

    OfficeLocation toOfficeLocationEntity(OfficeLocationDto officeLocationDto);
}
