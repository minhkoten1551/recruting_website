package com.internship.jobportal.model.meeting.view;

import com.internship.jobportal.model.User;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface MeetingView {
    @Value("#{target.getInterviewer().getUsername()}")
    String getInterviewerName();

    @Value("#{target.getInterviewer().getId()}")
    Long getInterviwerId();
}
