package com.internship.jobportal.model.meeting;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.candidate.Resume;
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

    @Override
    public int hashCode() {
        return Objects.hash(id, officeLocation, title, date, position,
                interviewer, recruiter, candidate, startHour, endHour, application, type, meetingLink, status);
    }

    @Override
    public String toString() {
        return "Meeting {" +
                "id=" + id +
                ", officeLocation=" + officeLocation +
                ", title=" + title +
                ", time=" + date +
                ", position=" + position +
                ", interviewer=" + interviewer +
                ", assigned_by=" + recruiter +
                ", candidate=" + candidate +
                ", startHour=" + startHour +
                ", endHour=" + endHour +
                ", attachedCvId=" + application +
                ", type=" + type +
                ", meetingLink=" + meetingLink +
                ", status=" + status + "}";
    }
}
