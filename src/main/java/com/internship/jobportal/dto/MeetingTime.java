package com.internship.jobportal.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
public class MeetingTime {
    @JsonFormat(pattern = "dd-MM-yyyy")
    @Schema(
            example = "03-12-2023"
    )
    private LocalDate meetingDate;
    @Schema(
            example = "12:00"
    )
    private LocalTime startHour;
    @Schema(
            example = "13:00"
    )
    private LocalTime endHour;

    public static boolean isCollapsed(MeetingTime src, MeetingTime dest) {
        if (src.meetingDate != dest.meetingDate) {
            return false;
        }
        return (src.startHour.isBefore(dest.startHour) && src.endHour.isBefore(dest.startHour))
                || (src.startHour.isAfter(dest.endHour) && src.endHour.isAfter(dest.endHour));
    }
}
