package com.internship.jobportal.model.meeting;

import com.internship.jobportal.model.User;
import jakarta.persistence.*;

@Entity
public class UserMeeting {
    public static int STATUS_INVITED = 1;
    public static int STATUS_ACCEPTED = 2;
    public static int STATUS_REJECTED = 3;

    @EmbeddedId
    UserMeetingKey id;

    @ManyToOne
    @MapsId("user_id")
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne
    @MapsId("meeting_id")
    @JoinColumn(name = "meeting_id")
    Meeting meeting;

    int meetingStatus;

    public UserMeeting(){}

    public UserMeeting(UserMeetingKey id, User user, Meeting meeting, int meetingStatus){
        super();
        this.id=id;
        this.user=user;
        this.meeting=meeting;
        this.meetingStatus=meetingStatus;
    }

    public UserMeetingKey getId(){
        return id;
    }
    public void setId(UserMeetingKey id){
        this.id=id;
    }

    public User getUser(){
        return user;
    }
    public void setUser(User user){
        this.user=user;
    }

    public Meeting getMeeting(){
        return meeting;
    }
    public void setMeeting(Meeting meeting){
        this.meeting=meeting;
    }

    public int getMeetingStatus(){
        return meetingStatus;
    }
    public void setMeetingStatus(int meetingStatus){
        this.meetingStatus=meetingStatus;
    }
}
