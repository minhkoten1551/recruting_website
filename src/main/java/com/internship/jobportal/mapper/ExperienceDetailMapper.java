package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.candidate.ExperienceDetailDto;
import com.internship.jobportal.model.candidate.ExperienceDetail;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExperienceDetailMapper {
    ExperienceDetail toExperienceDetail(ExperienceDetailDto experienceDetailDto);

    ExperienceDetailDto toExperienceDetailDto(ExperienceDetail experienceDetail);

}
