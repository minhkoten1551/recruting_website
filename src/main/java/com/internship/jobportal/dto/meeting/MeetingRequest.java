package com.internship.jobportal.dto.meeting;


import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import com.internship.jobportal.model.contanst.InterviewType;
import com.internship.jobportal.model.contanst.MeetingStatus;
import com.internship.jobportal.validator.ValidEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.annotation.Nullable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MeetingRequest implements Serializable {
    private Long officeLocationId;
    private String title;
    private LocalDate date;
    private String position;
    private LocalTime startHour;
    private LocalTime endHour;
    private Long interviewerId;
    private Long assignedById;
    private Long candidateId;
    private Long attachedCvId;
    @ValidEnum(enumClass = InterviewType.class, message="'${validatedValue}' is not a valid value (['OFFLINE', 'ONLINE'])")
    @Nullable
    private String type;
    private String meetingLink;
    @ValidEnum(enumClass = MeetingStatus.class, message="'${validatedValue}' is not a valid value (['SCHEDULED', 'COMPLETED', 'DELETED'])")
    @Nullable
    private String status;
}


