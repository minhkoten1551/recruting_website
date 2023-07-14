package com.intership.jobportal.model.meeting;


import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "statuses")
public class Status {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @Column(name = "status", updatable = false, nullable = false)
    private String status;

    @OneToMany(mappedBy = "status", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Meeting> meetings;

    public Status() {}
    public Status(final String status) {
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public Set<Meeting> getMeetings() {
        return meetings;
    }

    public void setAppointments(final Set<Meeting> meetings) {
        this.meetings = meetings;
    }
}