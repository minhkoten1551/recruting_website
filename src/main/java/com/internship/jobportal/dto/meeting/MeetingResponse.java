package com.internship.jobportal.dto.meeting;

import com.internship.jobportal.dto.profile.ProfileEmail;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class MeetingResponse extends MeetingBase{
    private Long id;
    private OfficeLocationDto officeLocation;
    private ProfileEmail interviewer;
    private ProfileEmail candidate;
    private ApplicationDto application;
}
