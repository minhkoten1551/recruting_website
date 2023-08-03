package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingQuestionDTO;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.exception.ExistingException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.MeetingMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.MeetingQuestion;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.repository.*;
import com.internship.jobportal.repository.OfficeLocationRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.MeetingService;
import jakarta.mail.internet.MimeMessage;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;

@RequiredArgsConstructor
@Service
@Transactional
public class MeetingServiceImpl implements MeetingService {
    private final QuestionRepository questionRepository;
    private final MeetingQuestionRepository meetingQuestionRepository;
    private final MeetingRepository meetingRepository;
    private final OfficeLocationRepository officeLocationRepo;
    private final UserRepository userRepository;
    private final MeetingMapper meetingMapper;
    private final JavaMailSender mailSender;
    private final ApplicationRepository applicationRepository;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public List<MeetingResponse> getAllMeetings(){
        List<Meeting> meetings = new ArrayList<>();
        meetings.addAll(meetingRepository.findAll());
        return meetingMapper.meetingToResponseList(meetings);
    }

    @Override
    public List<MeetingResponse> getMeetingByDate(LocalDate date) {
        List<Meeting> meetingList = meetingRepository.getMeetingByDate(date);
        if (meetingList.isEmpty()) {
            throw new ResourceNotFoundException("There is no meeting scheduled for this date");
        }
        return meetingMapper.meetingToResponseList(meetingList);
    }

    @Override
    public ResponseTemplate<List<MeetingResponse>> getMeetingByInterviewerId(Long id) {
        List<Meeting> meetingList = meetingRepository.getMeetingByInterviewerId(id);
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
    public ResponseTemplate<MeetingResponse> create(MeetingRequest request) {

        OfficeLocation officeLocation = officeLocationRepo.findById(request.getOfficeLocationId())
                .orElseThrow(() -> new ResourceNotFoundException("Office location not found with id=" + request.getOfficeLocationId()));
        User candidate = userRepository.findById(request.getCandidateId())
                .orElseThrow(() -> new ResourceNotFoundException("User with id=" + request.getCandidateId() + " not found"));
        User recruiter = userRepository.findById(request.getAssignedById())
                .orElseThrow(() -> new ResourceNotFoundException("User with id=" + request.getAssignedById() + " not found"));
        User interviewer = userRepository.findById(request.getInterviewerId())
                .orElseThrow(() -> new ResourceNotFoundException("User with id=" + request.getInterviewerId() + " not found"));
//        Map<String, Optional<User>> participants = new HashMap<>();
//        participants.put("RECRUITER", userRepository.findUserByIdAndRolesContaining(request.getAssignedById(), Set< Role >("RECRUITER")))
        Meeting meeting = meetingMapper.toMeetingEntity(request);

        meeting.setOfficeLocation(officeLocation);
        meeting.setCandidate(candidate);
        meeting.setInterviewer(interviewer);
        meeting.setAssignedBy(recruiter);

        // Resolve for application
        Application application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new ResourceNotFoundException("Application with id=" + request.getApplicationId() + "cannot found"));
        if(application.getStatus() == ApplicationStatus.NEW || application.getStatus() == ApplicationStatus.REVIEWED){
            application.setStatus(ApplicationStatus.IN_PROGRESS);
        }
        else{
            throw new ExistingException("Application Resolved");
        }
        meeting.setApplication(applicationRepository.save(application));
        MeetingResponse meetingToResponse = meetingMapper.meetingToResponse(meetingRepository.save(meeting));

        // send meeting's information after created
        mailMeetingInfo(candidate, interviewer, meeting);

        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Created Successfully")
                .data(meetingToResponse)
                .build();
    }

    private void mailMeetingInfo(User candidate, User interviewer, Meeting meeting) {
//        String officeName = meeting.getOfficeLocation().getOfficeName();
//        String street = meeting.getOfficeLocation().getStreet();
//        String district = meeting.getOfficeLocation().getDistrict();
//        String city = meeting.getOfficeLocation().getCity();

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();

            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom(fromEmail);
            mimeMessageHelper.setTo(candidate.getEmail());
            mimeMessageHelper.setCc(interviewer.getEmail());
            mimeMessageHelper.setSubject("New Meeting Notification");
            mimeMessageHelper.setText("This is your latest scheduled meeting: " + "\n"
                    + "Title: " + meeting.getTitle() + "\nPosition: " + meeting.getPosition()
                    + "\nDate: " + meeting.getDate() + "\nLocation: " + meeting.getOfficeLocation().getOfficeName()
                    + "\nTime: " + meeting.getStartHour() + " - " + meeting.getEndHour()
                    + "\nType: " + meeting.getType()
                    + "\nMeeting Link: " + meeting.getMeetingLink()
                    + "\n\nPlease take note and be on time!");

            mailSender.send(mimeMessage);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResponseTemplate<MeetingResponse> find(long id) {
        Meeting meeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)));
        MeetingResponse meetingToResponse = meetingMapper.meetingToResponse(meeting);
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully found")
                .data(meetingToResponse)
                .build();
    }

    @Override
    public ResponseTemplate<MeetingResponse> update(Long id, MeetingRequest request) {
        Meeting meeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown ID %s", id)));

        OfficeLocation officeLocation = officeLocationRepo.getReferenceById(request.getOfficeLocationId());
        User userCandidate = userRepository.getReferenceById(request.getCandidateId());
        User userInterviewer = userRepository.getReferenceById(request.getInterviewerId());


        if (request.getOfficeLocationId() != null) {
            meeting.setOfficeLocation(
                    officeLocationRepo.findById(request.getOfficeLocationId()).get()
            );
        }
        if (request.getTitle() != null) {
            meeting.setTitle(request.getTitle());
        }
        if (request.getDate() != null) {
            meeting.setDate(request.getDate());
        }
        if (request.getPosition() != null) {
            meeting.setPosition(request.getPosition());
        }
        if (request.getStartHour() != null) {
            meeting.setStartHour(request.getStartHour());
        }
        if (request.getEndHour() != null) {
            meeting.setEndHour(request.getEndHour());
        }
        if (request.getType() != null) {
            meeting.setType(request.getType());
        }
        if (request.getMeetingLink() != null) {
            meeting.setMeetingLink(request.getMeetingLink());
        }
        if (request.getStatus() != null) {
            meeting.setStatus(request.getStatus());
        }

        // Update to database
        Meeting updatedMeeting = meetingRepository.save(meeting);

        // send meeting's information after created
        mailMeetingInfo(userCandidate, userInterviewer, meeting);
// TODO: fix this error
        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Created Successfully")
                .data(meetingMapper.meetingToResponse(updatedMeeting))
                .build();
    }

    @Override
    public boolean delete(final Long id) {
        Meeting meeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown id %s", id)));

        meetingRepository.delete(meeting);
        return true;
    }

    public ResponseTemplate<MeetingQuestionDTO> addMeetingQuestion(Long meetingId, Long questionId,
        String note, int mark) {

        Meeting meeting = meetingRepository.findById(meetingId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Meeting cannot found with id=" + meetingId));

        Question question = questionRepository.findById(questionId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Question cannot found with id=" + questionId));
        MeetingQuestion meetingQuestionSave = meetingQuestionRepository.save(
            new MeetingQuestion(question.getId(), meeting.getId(), note, mark));

        return ResponseTemplate.<MeetingQuestionDTO>builder()
            .code(HttpStatus.OK.value())
            .messages("Successfully")
            .data(new MeetingQuestionDTO(meetingQuestionSave.getMeetingId(),
                meetingQuestionSave.getQuestionId(), meetingQuestionSave.getNote(),
                meetingQuestionSave.getMark()))
            .build();
    }
}


