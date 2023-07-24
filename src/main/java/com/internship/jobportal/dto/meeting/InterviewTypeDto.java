package com.internship.jobportal.dto.meeting;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InterviewTypeDto implements Serializable {
    private Long id;
    private String type;

}
