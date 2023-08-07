package com.internship.jobportal.model.meeting.view;

import org.springframework.beans.factory.annotation.Value;


public interface MeetingView {
    @Value("#{target.getInterviewer().getUsername()}")
    String getInterviewerName();

    @Value("#{target.getInterviewer().getId()}")
    Long getInterviewerId();
}
