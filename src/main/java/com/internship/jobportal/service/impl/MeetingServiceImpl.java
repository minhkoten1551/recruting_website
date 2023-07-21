package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.mapper.MeetingMapper;
import com.internship.jobportal.model.Account;
import com.internship.jobportal.model.meeting.InterviewType;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.Status;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.repository.AccountRepository;
import com.internship.jobportal.repository.InterviewTypeRepository;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.OfficeLocationRepo;
import com.internship.jobportal.repository.StatusRepository;
import com.internship.jobportal.service.MeetingService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MeetingServiceImpl implements MeetingService {
    private final MeetingRepository meetingRepository;
    private final StatusRepository statusRepository;
    private final OfficeLocationRepo officeLocationRepo;
    private final AccountRepository accountRepository;
    private final InterviewTypeRepository interviewTypeRepository;
    private final MeetingMapper meetingMapper;
    private final JavaMailSender mailSender;

    @Override
    public List<MeetingResponse> getMeetingByDate(LocalDate date) {
        List<Meeting> meetingList = meetingRepository.getMeetingByDate(date);
        if (meetingList.isEmpty()) {
            throw new ResourceNotFoundException("There is no meeting scheduled for this date");
        }
        return meetingMapper.meetingToResponseList(meetingList);
    }

    @Override
    public ResponseTemplate<MeetingResponse> createMeeting(MeetingRequest request) {
        OfficeLocation officeLocation = officeLocationRepo.getReferenceById(request.getOfficeLocation()
            .getId());
        Status status = statusRepository.getReferenceById(request.getStatus().getId());
        Account accountInterviewer = accountRepository.getReferenceById(request.getInterviewer().getId());
        Account accountRecruiter = accountRepository.getReferenceById(request.getAssignedBy()
            .getId());
        Account accountCandidate = accountRepository.getReferenceById(request.getCandidate().getId());
        InterviewType type = interviewTypeRepository.getReferenceById(request.getType().getId());

        Meeting meeting = new Meeting();

        meeting.setOfficeLocation(officeLocation);
        meeting.setTitle(request.getTitle());
        meeting.setDate(request.getDate());
        meeting.setDescription(request.getDescription());
        meeting.setStartHour(request.getStartHour());
        meeting.setEndHour(request.getEndHour());
        meeting.setInterviewer(accountInterviewer);
        meeting.setAssignedBy(accountRecruiter);
        meeting.setCandidate(accountCandidate);
        meeting.setType(type);
        meeting.setMeetingLink(request.getMeetingLink());
        meeting.setStatus(status);

        meetingRepository.save(meeting);

        MeetingResponse meetingResponse = new MeetingResponse();

        meetingResponse.setOfficeLocation(request.getOfficeLocation());
        meetingResponse.setTitle(request.getTitle());
        meetingResponse.setDate(request.getDate());
        meetingResponse.setDescription(request.getDescription());
        meetingResponse.setStartHour(request.getStartHour());
        meetingResponse.setEndHour(request.getEndHour());
        meetingResponse.setInterviewer(request.getInterviewer());
        meetingResponse.setAssignedBy(request.getAssignedBy());
        meetingResponse.setCandidate(request.getCandidate());
        meetingResponse.setType(request.getType());
        meetingResponse.setMeetingLink(request.getMeetingLink());
        meetingResponse.setStatus(request.getStatus());

        ResponseTemplate<MeetingResponse> responseTemplate = new ResponseTemplate<>();
        responseTemplate.setCode(HttpStatus.CREATED.value());
        responseTemplate.setMessage("Created successfully!");
        responseTemplate.setData(meetingResponse);

        // send meeting's information after created
        sendInfo(accountCandidate.getEmail(), request.getTitle(), request.getDescription(),
            request.getDate(), request.getOfficeLocation().getOfficeName(), request.getType().getType(),
            request.getMeetingLink(), request.getStartHour(), request.getEndHour());

        return responseTemplate;
    }

    private void sendInfo(String emailAddress, String title, String description, LocalDate date, String officeLocation,
        String type, String meetingLink, LocalTime startHour, LocalTime endHour) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();

            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom("phongvugia@gmail.com");
            mimeMessageHelper.setTo(emailAddress);
            mimeMessageHelper.setSubject("New Meeting Notification");
            mimeMessageHelper.setText("This is your latest scheduled meeting: " + "\n"
                + "Title: " + title + "\nDescription: " + description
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
                        .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown id %s", id)))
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
            .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown ID %s", id)));

        OfficeLocation officeLocation = officeLocationRepo.getById(request.getOfficeLocation()
            .getId());
        Status status = statusRepository.getById(request.getStatus().getId());
        InterviewType type = interviewTypeRepository.getReferenceById(request.getType().getId());

        meeting.setOfficeLocation(officeLocation);
        meeting.setTitle(request.getTitle());
        meeting.setDate(request.getDate());
        meeting.setDescription(request.getDescription());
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
        meetingResponse.setDescription(request.getDescription());
        meetingResponse.setStartHour(request.getStartHour());
        meetingResponse.setEndHour(request.getEndHour());
        meetingResponse.setType(request.getType());
        meetingResponse.setMeetingLink(request.getMeetingLink());
        meetingResponse.setStatus(request.getStatus());

        ResponseTemplate<MeetingResponse> responseTemplate = new ResponseTemplate<>();
        responseTemplate.setCode(HttpStatus.CREATED.value());
        responseTemplate.setMessage("Updated successfully!");
        responseTemplate.setData(meetingResponse);

        return responseTemplate;
    }

    public ResponseTemplate<MeetingResponse> delete(final Long id) {
        final Meeting foundMeeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Unknown id %s", id)));

        meetingRepository.delete(foundMeeting);

        var deleteMeeting = from(foundMeeting);
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully deleted")
                .data(deleteMeeting)
                .build();
    }

    public Status findStatus(String status) {
        return statusRepository
                .findOne(Example.of(new Status(status)))
                .orElseThrow(() -> new IllegalArgumentException(
                        String.format("Unknown status %s", status,", must be match with either Scheduled, Completed or Canceled")));
    }

    private static MeetingResponse from(Meeting meeting){
        return new MeetingResponse(
                meeting.getId(),
                meeting.getDate(),
                meeting.getStartHour(),
                meeting.getEndHour(),
                meeting.getCandidateName(),
                meeting.getPosition(),
                meeting.getInterviewerName(),
                meeting.getStatus().getStatus()
        );
    }
}


