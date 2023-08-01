package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.candidate.EducationDetailDto;
import com.internship.jobportal.model.candidate.EducationDetail;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EducationDetailMapper {
    EducationDetail toEducationDetail(EducationDetailDto educationDetailDto);

    EducationDetailDto toEducationDetailDto(EducationDetail educationDetail);

}
