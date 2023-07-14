package com.internship.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String SkillSetName;

    @JsonIgnore
    @OneToMany(mappedBy = "SkillID", cascade = CascadeType.ALL)
    private List<CandidateSkill> CandidateSkills;
}
