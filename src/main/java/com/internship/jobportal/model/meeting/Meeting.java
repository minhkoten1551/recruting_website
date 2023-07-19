package com.internship.jobportal.model.meeting;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "meetings")
public class Meeting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private long id;

    @Column(name = "meeting_title")
    private String title;

    @Column(name = "assigned_user")
    private String assignedFullName;

    @Column(name = "candidate")
    private String candidateName;

    @Column(name = "date")
    private Date time;

    @Column(name = "meeting_description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id")
    private Status status;

    public Meeting(){}

    public Meeting(String title, String assignedFullName, String candidateName, Date time, String description, Status status){
        super();
        this.title=title;
        this.assignedFullName=assignedFullName;
        this.candidateName=candidateName;
        this.time=time;
        this.description=description;
        this.status = status;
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

    public String getAssignedFullName(){return assignedFullName;}
    public void setAssignedFullName(String assignedFullName){this.assignedFullName=assignedFullName;}

    public String getCandidateName(){return candidateName;}
    public void setCandidateName(String candidateName){this.candidateName=candidateName;}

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

    public Status getStatus(){
        return status;
    }
    public void setStatus(Status status){
        this.status = status;
    }
}

