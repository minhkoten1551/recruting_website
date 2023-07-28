package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.candidate.CandidateSkillDto;
import com.internship.jobportal.model.candidate.CandidateSkill;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CandidateSkillMapper {
    CandidateSkillDto toCandidateSkillDto(CandidateSkill candidateSkill);

    CandidateSkill toCandidateSkill(CandidateSkillDto skillDto);

}
