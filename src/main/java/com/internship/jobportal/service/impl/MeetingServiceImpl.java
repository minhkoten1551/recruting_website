package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.meeting.InterviewTypeDto;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.dto.StatusDto;
import com.internship.jobportal.dto.post.OfficeLocationDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.MeetingMapper;
import com.internship.jobportal.mapper.OfficeLocationMapper;
import com.internship.jobportal.mapper.UserMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.meeting.InterviewType;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.Status;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.repository.*;
import com.internship.jobportal.repository.OfficeLocationRepository;
import com.internship.jobportal.repository.UserRepository1;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.MeetingService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;

@RequiredArgsConstructor
@Service
public class MeetingServiceImpl implements MeetingService {
    private final MeetingRepository meetingRepository;
    private final StatusRepository statusRepository;
    private final OfficeLocationRepository officeLocationRepo;
    private final UserRepository1 userRepository;
    private final InterviewTypeRepository interviewTypeRepository;

    private final MeetingMapper meetingMapper;
    private final JavaMailSender mailSender;
    private final UserMapper userMapper;
    private final OfficeLocationMapper officeMapper;

    @Override
    public List<MeetingResponse> getMeetingByDate(LocalDate date) {
        List<Meeting> meetingList = meetingRepository.getMeetingByDate(date);
        if (meetingList.isEmpty()) {
            throw new ResourceNotFoundException("There is no meeting scheduled for this date");
        }
        return meetingMapper.meetingToResponseList(meetingList);
    }

    @Override
    public ResponseTemplate<List<MeetingResponse>> getMeetingByInterviewerEmail(String email) {
        List<Meeting> meetingList = meetingRepository.getMeetingByInterviewerEmail(email);
        if (meetingList.isEmpty()) {
            throw new ResourceNotFoundException("There is no meeting scheduled for this interviewer");
        }
        return ResponseTemplate.<List<MeetingResponse>>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Created Successfully")
                .data(meetingMapper.meetingToResponseList(meetingList))
                .build();
    }

    @Override
    public ResponseTemplate<MeetingResponse> createMeeting(MeetingRequest request) {
        OfficeLocation officeLocation = officeLocationRepo.getReferenceById(request.getOfficeLocation()
            .getId());
        Status status = statusRepository.getReferenceById(request.getStatus().getId());
        User userInterviewer = userRepository.getReferenceById(request.getInterviewer().getId());
        User userRecruiter = userRepository.getReferenceById(request.getAssignedBy()
            .getId());
        User userCandidate = userRepository.getReferenceById(request.getCandidate().getId());
        InterviewType type = interviewTypeRepository.getReferenceById(request.getType().getId());

        Meeting meeting = new Meeting();

        meeting.setOfficeLocation(officeLocation);
        meeting.setTitle(request.getTitle());
        meeting.setDate(request.getDate());
        meeting.setPosition(request.getPosition());
        meeting.setStartHour(request.getStartHour());
        meeting.setEndHour(request.getEndHour());
        meeting.setInterviewer(userInterviewer);
        meeting.setAssignedBy(userRecruiter);
        meeting.setCandidate(userCandidate);
        meeting.setType(type);
        meeting.setMeetingLink(request.getMeetingLink());
        meeting.setStatus(status);

        meetingRepository.save(meeting);

        MeetingResponse meetingResponse = new MeetingResponse();

        meetingResponse.setOfficeLocation(request.getOfficeLocation());
        meetingResponse.setTitle(request.getTitle());
        meetingResponse.setDate(request.getDate());
        meetingResponse.setPosition(request.getPosition());
        meetingResponse.setStartHour(request.getStartHour());
        meetingResponse.setEndHour(request.getEndHour());
        meetingResponse.setInterviewer(request.getInterviewer());
        meetingResponse.setAssignedBy(request.getAssignedBy());
        meetingResponse.setCandidate(request.getCandidate());
        meetingResponse.setType(request.getType());
        meetingResponse.setMeetingLink(request.getMeetingLink());
        meetingResponse.setStatus(request.getStatus());

        // send meeting's information after created
        sendInfo(userCandidate.getEmail(), request.getTitle(), request.getPosition(),
            request.getDate(), request.getOfficeLocation().getOfficeName(), request.getType().getType(),
            request.getMeetingLink(), request.getStartHour(), request.getEndHour());

        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Created Successfully")
                .data(meetingResponse)
                .build();
    }

    private void sendInfo(String emailAddress, String title, String position, LocalDate date, String officeLocation,
        String type, String meetingLink, LocalTime startHour, LocalTime endHour) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();

            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom("phongvugia@gmail.com");
            mimeMessageHelper.setTo(emailAddress);
            mimeMessageHelper.setSubject("New Meeting Notification");
            mimeMessageHelper.setText("This is your latest scheduled meeting: " + "\n"
                + "Title: " + title + "\nPosition: " + position
                + "\nDate: " + date + "\nLocation: " + officeLocation
                + "\nTime: " + startHour + " - " + endHour
                + "\nType: " + type
                + "\nMeeting Link: " + meetingLink
                + "\n\nPlease take note and be on time!");

            mailSender.send(mimeMessage);

            System.out.println("Email sent successfully!");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseTemplate<MeetingResponse> find(long id){
        var findMeeting = from(
                meetingRepository
                        .findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)))
        );
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully found")
                .data(findMeeting)
                .build();
    }

    @Override
    public ResponseTemplate<MeetingResponse> updateMeeting(Long id, MeetingRequest request) {
        Meeting meeting = meetingRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown ID %s", id)));

        OfficeLocation officeLocation = officeLocationRepo.getById(request.getOfficeLocation()
            .getId());
        Status status = statusRepository.getById(request.getStatus().getId());
        InterviewType type = interviewTypeRepository.getReferenceById(request.getType().getId());
        User userCandidate = userRepository.getReferenceById(request.getCandidate().getId());

        meeting.setOfficeLocation(officeLocation);
        meeting.setTitle(request.getTitle());
        meeting.setDate(request.getDate());
        meeting.setPosition(request.getPosition());
        meeting.setStartHour(request.getStartHour());
        meeting.setEndHour(request.getEndHour());
        meeting.setType(type);
        meeting.setMeetingLink(request.getMeetingLink());
        meeting.setStatus(status);

        meetingRepository.save(meeting);

        MeetingResponse meetingResponse = new MeetingResponse();

        meetingResponse.setOfficeLocation(request.getOfficeLocation());
        meetingResponse.setTitle(request.getTitle());
        meetingResponse.setDate(request.getDate());
        meetingResponse.setPosition(request.getPosition());
        meetingResponse.setStartHour(request.getStartHour());
        meetingResponse.setEndHour(request.getEndHour());
        meetingResponse.setType(request.getType());
        meetingResponse.setMeetingLink(request.getMeetingLink());
        meetingResponse.setStatus(request.getStatus());

        sendInfo(userCandidate.getEmail(), request.getTitle(), request.getPosition(),
            request.getDate(), request.getOfficeLocation().getOfficeName(), request.getType().getType(),
            request.getMeetingLink(), request.getStartHour(), request.getEndHour());

        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully found")
                .data(meetingResponse)
                .build();
    }

    public ResponseTemplate<MeetingResponse> delete(final Long id) {
        final Meeting foundMeeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)));

        meetingRepository.delete(foundMeeting);

        var deleteMeeting = from(foundMeeting);
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully deleted")
                .data(deleteMeeting)
                .build();
    }

    private MeetingResponse from(Meeting meeting){
        OfficeLocationDto getLocation = officeMapper.toOfficeLocationDto(meeting.getOfficeLocation());

        AccountDto getInterviewer = userMapper.toUserDto(meeting.getInterviewer());
        AccountDto getAssigned = userMapper.toUserDto(meeting.getAssignedBy());
        AccountDto getCandidate = userMapper.toUserDto(meeting.getCandidate());

        InterviewTypeDto getType = meetingMapper.toDto(meeting.getType());
        StatusDto getStatus = meetingMapper.toDto(meeting.getStatus());
        return new MeetingResponse(
                meeting.getId(),
                getLocation,
                meeting.getTitle(),
                meeting.getDate(),
                meeting.getPosition(),
                meeting.getStartHour(),
                meeting.getEndHour(),
                getInterviewer,
                getAssigned,
                getCandidate,
                getType,
                meeting.getMeetingLink(),
                getStatus
        );
    }
}


