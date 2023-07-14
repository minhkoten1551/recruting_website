package com.intership.jobportal.dto.meeting;

import com.intership.jobportal.model.meeting.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MeetingResponse{

    public long id;
    public String title;
    public Date time;
    public String description;
    public Status userMeetingStatus;
}
