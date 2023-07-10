package com.intership.jobportal.mapper;

import com.intership.jobportal.dto.candidate.ResumeDto;
import com.intership.jobportal.model.candidate.Resume;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ResumeMapper {

    ResumeMapper INSTANCE = Mappers.getMapper(ResumeMapper.class);

    @Mapping(target = "viewUrl", ignore = true)
    ResumeDto toResumeDto(Resume resume);

    Resume toResumeEntity(ResumeDto resumeDto);
}
