package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingQuestionDTO;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.exception.DuplicateResourceException;
import com.internship.jobportal.exception.ExistingException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.MeetingMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.contanst.InterviewType;
import com.internship.jobportal.model.contanst.MeetingStatus;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.MeetingQuestion;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.repository.*;
import com.internship.jobportal.repository.OfficeLocationRepository;
import com.internship.jobportal.repository.auth.RoleRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.MeetingService;
import jakarta.mail.internet.MimeMessage;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.*;
import java.time.format.DateTimeFormatter;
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
        User interviewer = userRepository.findById(request.getInterviewerId())
                .orElseThrow(() -> new ResourceNotFoundException("User with id=" + request.getInterviewerId() + " not found"));
//        Map<String, Optional<User>> participants = new HashMap<>();
//        participants.put("RECRUITER", userRepository.findUserByIdAndRolesContaining(request.getAssignedById(), Set< Role >("RECRUITER")))

        // Check for user's role
        if(!candidate.getRoles().toString().equals("CANDIDATE")){
            throw new ResourceNotFoundException("User with id=" + request.getCandidateId() + " is not a candidate");
        } else if(!interviewer.getRoles().toString().equals("INTERVIEWER")){
            throw new ResourceNotFoundException("User with id=" + request.getInterviewerId() + " is not an interviewer");
        }

        // Check for existing meeting
        if(meetingRepository.existsInterviewerIdAndStartHour(interviewer.getId(), request.getStartHour())){
            throw new DuplicateResourceException("This interviewer already have meeting in this hour");
        }
        if(meetingRepository.existsCandidateIdAndStartHour(candidate.getId(), request.getStartHour())){
            throw new DuplicateResourceException("This candidate already have meeting in this hour");
        }

        Meeting meeting = meetingMapper.toMeetingEntity(request);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User recruiter = ((User) auth.getPrincipal());

        meeting.setOfficeLocation(officeLocation);
        meeting.setCandidate(candidate);
        meeting.setInterviewer(interviewer);
        meeting.setAssignedBy(recruiter);
        meeting.setStatus(MeetingStatus.SCHEDULED);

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
    public ResponseTemplate<MeetingResponse> update(Long id, Map<String, Object> fields) {
        Meeting meeting = meetingRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Unknown ID %s", id)));
        fields.forEach((key, value) ->{
            Field field = ReflectionUtils.findField(Meeting.class, key.toString());
            field.setAccessible(true);
            Class<?> type = field.getType();
            if (type.equals(LocalDate.class)) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                value = LocalDate.parse((String) value, formatter);
            } else if(type.equals(LocalTime.class)){
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm");
                value = LocalTime.parse((String) value, formatter);
            } else if (type.equals(MeetingStatus.class)){
                value = MeetingStatus.valueOf((String) value);
            } else if (type.equals(InterviewType.class)){
                value = InterviewType.valueOf((String) value);
            }
            ReflectionUtils.setField(field, meeting, value);
        });

        // Update to database
        Meeting updatedMeeting = meetingRepository.save(meeting);

        // send meeting's information after created
        User userCandidate = userRepository.getReferenceById(meeting.getCandidate().getId());
        User userInterviewer = userRepository.getReferenceById(meeting.getInterviewer().getId());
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
        var applicationId = meeting.getApplication().getId();
        Application application = applicationRepository.findById(applicationId).get();
        application.setStatus(ApplicationStatus.REJECTED);
        applicationRepository.save(application);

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


