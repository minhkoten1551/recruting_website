package com.internship.jobportal.model.meeting;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@Table(name = "meetings")
public class Meeting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private long id;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "start_hour")
    private LocalTime startHour;

    @Column(name = "end_hour")
    private LocalTime endHour;

    @Column(name = "candidate")
    private String candidateName;

    @Column(name = "position")
    private String position;

    @Column(name = "interviewer")
    private String interviewerName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id")
    private Status status;

    public Meeting(){}

    public Meeting(LocalDate date, LocalTime startHour, LocalTime endHour,
                   String candidateName, String position, String interviewerName, Status status){
        super();
        this.date=date;
        this.startHour=startHour;
        this.endHour=endHour;
        this.candidateName=candidateName;
        this.position=position;
        this.interviewerName=interviewerName;
        this.status = status;
    }
}


