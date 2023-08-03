package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.profile.ProfileDto;
import com.internship.jobportal.dto.profile.ProfileRequest;
import com.internship.jobportal.dto.profile.ProfileResponse;
import com.internship.jobportal.model.candidate.Profile;
import java.util.List;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    uses = {CandidateSkillMapper.class, EducationDetailMapper.class, ExperienceDetailMapper.class, ResumeMapper.class}
)
public interface ProfileMapper {

    ProfileMapper INSTANCE = Mappers.getMapper(ProfileMapper.class);

    @Mapping(target = "candidateSkills", ignore = true)
    @Mapping(target = "educationDetails", ignore = true)
    @Mapping(target = "experienceDetails", ignore = true)
    @Mapping(target = "resumes", ignore = true)
    Profile toProfileEntity(ProfileRequest profileRequest);

    ProfileResponse toProfileResponse(Profile profile);

    List<ProfileResponse> toProfileResponseList(List<Profile> profileList);

}
