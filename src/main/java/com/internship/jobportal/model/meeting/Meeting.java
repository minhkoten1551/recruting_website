//package com.internship.jobportal.model.meeting;
//
//import com.internship.jobportal.model.User;
//import com.internship.jobportal.model.candidate.Resume;
//import com.internship.jobportal.model.contanst.InterviewType;
//import com.internship.jobportal.model.contanst.MeetingStatus;
//import com.internship.jobportal.model.post.OfficeLocation;
//import jakarta.persistence.*;
//
//import java.io.Serializable;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.Objects;
//
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Entity
//@Table(name = "meetings")
//public class Meeting implements Serializable {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id", updatable = false)
//    private Long id;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "meeting_location_id", referencedColumnName = "id")
//    private OfficeLocation officeLocation;
//
//    @Column(name = "meeting_title")
//    private String title;
//
//    @Column(name = "date")
//    private LocalDate date;
//
//    @Column(name = "position")
//    private String position;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "interviewer_id", referencedColumnName = "id")
//    private User interviewer;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "assigned_by_recruiter_id", referencedColumnName = "id")
//    private User assignedBy;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "candidate_id", referencedColumnName = "id")
//    private User candidate;
//
//    @Column(name = "start_hour")
//    private LocalTime startHour;
//
//    @Column(name = "end_hour")
//    private LocalTime endHour;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "resume_id", referencedColumnName = "id")
//    private Resume attachedCvId;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private InterviewType type;
//
//    @Column(name = "link")
//    private String meetingLink;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private MeetingStatus status;
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, officeLocation, title, date, position,
//            interviewer, assignedBy, candidate, startHour, endHour, attachedCvId, type, meetingLink,  status);
//    }
//
//    @Override
//    public String toString() {
//        return "Meeting {" +
//            "id=" + id +
//            ", officeLocation=" + officeLocation +
//            ", title=" + title +
//            ", time=" + date +
//            ", position=" + position +
//            ", interviewer=" + interviewer +
//            ", assigned_by=" + assignedBy +
//            ", candidate=" + candidate +
//            ", startHour=" + startHour +
//            ", endHour=" + endHour +
//            ", attachedCvId=" + attachedCvId +
//            ", type=" + type +
//            ", meetingLink=" + meetingLink +
//            ", status=" + status + "}";
//    }
//}
