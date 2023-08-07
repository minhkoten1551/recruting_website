package com.internship.jobportal.model.meeting;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.contanst.InterviewType;
import com.internship.jobportal.model.contanst.MeetingStatus;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.post.OfficeLocation;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "meeting")
public class Meeting implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "meeting_location_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "meeting_office_location_fk")
    )
    private OfficeLocation officeLocation;

    @Column(name = "meeting_title")
    private String title;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "position")
    private String position;

    @ManyToOne
    @JoinColumn(
            name = "interviewer_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "meeting_interviewer_fk")
    )
    private User interviewer;

    @ManyToOne
    @JoinColumn(
            name = "assigned_by_recruiter_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "meeting_recruiter_fk")
    )
    private User recruiter;

    @ManyToOne
    @JoinColumn(
            name = "candidate_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "meeting_candidate_fk")
    )
    private User candidate;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "meeting")
    private List<MeetingQuestion> questions = new ArrayList<>();

    @Column(name = "start_hour")
    private LocalTime startHour;

    @Column(name = "end_hour")
    private LocalTime endHour;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "application_id",
            referencedColumnName = "id",
            unique = true,
            nullable = false,
            foreignKey = @ForeignKey(name = "meeting_application_fk")
    )
    private Application application;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InterviewType type;

    @Column(name = "link")
    private String meetingLink;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MeetingStatus status;

    @PreRemove
    void rollbackApplicationStatus() {
        this.getApplication().setStatus(ApplicationStatus.REVIEWED);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Meeting meeting = (Meeting) o;
        return Objects.equals(id, meeting.id) && Objects.equals(officeLocation, meeting.officeLocation) && Objects.equals(title, meeting.title) && Objects.equals(date, meeting.date) && Objects.equals(position, meeting.position) && Objects.equals(interviewer, meeting.interviewer) && Objects.equals(recruiter, meeting.recruiter) && Objects.equals(candidate, meeting.candidate) && Objects.equals(questions, meeting.questions) && Objects.equals(startHour, meeting.startHour) && Objects.equals(endHour, meeting.endHour) && Objects.equals(application, meeting.application) && type == meeting.type && Objects.equals(meetingLink, meeting.meetingLink) && status == meeting.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, officeLocation, title, date, position, interviewer, recruiter, candidate, questions, startHour, endHour, application, type, meetingLink, status);
    }

    @Override
    public String toString() {
        return "Meeting{" +
                "id=" + id +
                ", officeLocation=" + officeLocation +
                ", title='" + title + '\'' +
                ", date=" + date +
                ", position='" + position + '\'' +
                ", interviewer=" + interviewer +
                ", recruiter=" + recruiter +
                ", candidate=" + candidate +
                ", questions=" + questions +
                ", startHour=" + startHour +
                ", endHour=" + endHour +
                ", application=" + application +
                ", type=" + type +
                ", meetingLink='" + meetingLink + '\'' +
                ", status=" + status +
                '}';
    }
}
