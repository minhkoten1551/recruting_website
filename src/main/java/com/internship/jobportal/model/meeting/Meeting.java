package com.internship.jobportal.model.meeting;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Meeting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Date time;

    private String description;

    @OneToMany(mappedBy = "meeting")
    List<UserMeeting> userMeetingStatus;

    public Meeting(){}

    public Meeting(long id, String title, Date time, String description, List<UserMeeting> userMeetingStatus){
        super();
        this.id=id;
        this.title=title;
        this.time=time;
        this.description=description;
        this.userMeetingStatus=userMeetingStatus;
    }

    public Long getId(){
        return id;
    }
    public void setId(long id){
        this.id=id;
    }

    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title=title;
    }

    public Date getTime(){
        return time;
    }
    public void setTime(Date time){
        this.time=time;
    }

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description=description;
    }

    public List<UserMeeting> getUserMeetingStatus(){
        return userMeetingStatus;
    }
    public void setUserMeetingStatus(List<UserMeeting> userMeetingStatus){
        this.userMeetingStatus=userMeetingStatus;
    }
}
