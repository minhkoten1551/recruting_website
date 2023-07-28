package com.internship.jobportal.model.candidate;

import com.internship.jobportal.model.candidate.Profile;
import jakarta.persistence.*;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Getter
@Setter
@Table(name = "candidate_skill")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CandidateSkill implements Serializable {
    // Primary key
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_profile_id", nullable = false)
    private Profile profile;

    // Foreign keys
    @Column(name = "skill_description")
    private String skillDescription;

    @Column(name = "tool_description")
    private String toolDescription;

}
