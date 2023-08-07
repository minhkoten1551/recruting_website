package com.internship.jobportal.dto.meeting;

import com.internship.jobportal.dto.post.ApplicationRequest;
import com.internship.jobportal.dto.post.ApplicationResponse;
import com.internship.jobportal.dto.profile.ProfileEmail;
import com.internship.jobportal.dto.post.ApplicationDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.elasticsearch.search.profile.aggregation.ProfilingLeafBucketCollector;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MeetingResponse extends MeetingBase{
    private Long id;
    private OfficeLocationDto officeLocation;
    private ProfileEmail recruiter;
    private ProfileEmail interviewer;
    private ApplicationResponse application;
}
