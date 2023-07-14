package com.intership.jobportal.model.meeting;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "meetings")
public class Meeting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private long id;

    @Column(name = "meeting_title")
    private String title;

    @Column(name = "date")
    private Date time;

    @Column(name = "meeting_description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "status")
    private Status meetingStatus;

    public Meeting(){}

    public Meeting(long id, String title, Date time, String description, Status meetingStatus){
        super();
        this.id=id;
        this.title=title;
        this.time=time;
        this.description=description;
        this.meetingStatus = meetingStatus;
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

    public Status getMeetingStatus(){
        return meetingStatus;
    }
    public void setMeetingStatus(Status userMeetingStatus){
        this.meetingStatus =userMeetingStatus;
    }
}
