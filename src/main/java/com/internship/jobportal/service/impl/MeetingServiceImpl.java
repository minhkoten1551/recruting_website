package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.dto.MeetingTime;
import com.internship.jobportal.dto.question.MeetingQuestionDto;
import com.internship.jobportal.dto.question.QuestionSheet;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.meeting.MeetingRequest;
import com.internship.jobportal.dto.meeting.MeetingResponse;
import com.internship.jobportal.exception.DuplicateResourceException;
import com.internship.jobportal.exception.ExistingException;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.MeetingMapper;
import com.internship.jobportal.mapper.QuestionMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.contanst.InterviewType;
import com.internship.jobportal.model.contanst.MeetingStatus;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.cv.view.ApplicationView;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.MeetingQuestion;
import com.internship.jobportal.model.meeting.MeetingQuestionId;
import com.internship.jobportal.model.meeting.Question;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.repository.*;
import com.internship.jobportal.repository.OfficeLocationRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AccountService;
import com.internship.jobportal.service.MeetingService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RequiredArgsConstructor
@Service
@Transactional
public class MeetingServiceImpl implements MeetingService {
    private final MeetingQuestionRepository meetingQuestionRepository;
    private final MeetingRepository meetingRepository;
    private final OfficeLocationRepository officeLocationRepo;
    private final UserRepository userRepository;
    private final MeetingMapper meetingMapper;
    private final JavaMailSender mailSender;
    private final ApplicationRepository applicationRepository;

    @Value("${spring.mail.username}")
    private String fromEmail;
    private final QuestionMapper questionMapper;
    private final QuestionRepository questionRepository;
    private final AccountService accountService;

    public ResponseTemplate<Set<MeetingResponse>> getRelatedMeetings(UserDetails userDetails, Pageable pageable){
        User user = (User) userDetails;
        Set<Meeting> meetings = new HashSet<>();
        if (User.hasRole(user, "CANDIDATE")) {
            meetings.addAll(meetingRepository.findMeetingByCandidate(user));
        }
        else if(User.hasRole(user, "RECRUITER")){
            meetings.addAll(meetingRepository.findMeetingByRecruiter(user));
        }
        else if(User.hasRole(user, "INTERVIEWER")){
            meetings.addAll(meetingRepository.findMeetingByInterviewer(user));
        }
        return ResponseTemplate.<Set<MeetingResponse>>builder()
                        .code(HttpStatus.OK.value())
                        .data(meetingMapper.meetingToResponses(meetings))
                        .messages("Retrieved Successfully")
                        .build();
    }

    @Override
    public Set<MeetingResponse> getMeetingByDate(LocalDate date) {
        Set<Meeting> meetingList = meetingRepository.findByDate(date);
        return meetingMapper.meetingToResponses(meetingList);
    }

    @Override
    public ResponseTemplate<Set<MeetingResponse>> getMeetingByInterviewerId(Long id) {
        Set<Meeting> meetingList = meetingRepository.findMeetingByInterviewerId(id);
        return ResponseTemplate.<Set<MeetingResponse>>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Created Successfully")
                .data(meetingMapper.meetingToResponses(meetingList))
                .build();
    }

    @Override
    public ResponseTemplate<MeetingResponse> create(MeetingRequest request, UserDetails userDetails) {
        User recruiter = (User) userDetails;
        User candidate = userRepository.findById(request.getCandidateId())
                .orElseThrow(() -> new ResourceNotFoundException("User with id=" + request.getCandidateId() + " not found"));
        User interviewer = userRepository.findById(request.getInterviewerId())
                .orElseThrow(() -> new ResourceNotFoundException("User with id=" + request.getInterviewerId() + " not found"));
        OfficeLocation officeLocation = officeLocationRepo.findById(request.getOfficeLocationId())
                .orElseThrow(() -> new ResourceNotFoundException("Office location not found with id=" + request.getOfficeLocationId()));

        // Check for user's role
        if(!candidate.getRoles().toString().equals("CANDIDATE")){
            throw new ResourceNotFoundException("Candidate id=" + request.getCandidateId() + " is incorrect");
        } else if(!interviewer.getRoles().toString().equals("INTERVIEWER")){
            throw new ResourceNotFoundException("Interviewer id=" + request.getInterviewerId() + " is incorrect");
        }
        // whether interviewer is available
        if(!accountService.isInterviewerAvailable(interviewer.getId(), request.getMeetingTime())){
            throw new DuplicateResourceException("This Interviewer attends another meeting in the assigned time interval");
        }
        // whether the application made by the given candidate
        ApplicationView appView = applicationRepository.findOwnerById(request.getApplicationId());
        if (! appView.getOwnerId().equals(candidate.getId())) {
            throw new ResourceNotFoundException("Candidate id and Application owner id does not match");
        }
        // whether the application is already in progress or already resolved
        Application application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new ResourceNotFoundException("Application with id=" + request.getApplicationId() + "cannot found"));
        if(application.getStatus() == ApplicationStatus.NEW || application.getStatus() == ApplicationStatus.REVIEWED){
            application.setStatus(ApplicationStatus.IN_PROGRESS);
        }
        else{
            throw new ExistingException("Resolved Application");
        }

        Meeting meeting = meetingMapper.toMeetingEntity(request);
        meeting.setOfficeLocation(officeLocation);
        meeting.setCandidate(candidate);
        meeting.setInterviewer(interviewer);
        meeting.setRecruiter(recruiter);
        meeting.setApplication(applicationRepository.save(application));
        var response = meetingMapper.meetingToResponse(meetingRepository.save(meeting));

        // send meeting's information after created
        mailMeetingInfo(candidate, interviewer, meeting);

        return ResponseTemplate.<MeetingResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Created Successfully")
                .data(response)
                .build();
    }

    private void mailMeetingInfo(User candidate, User interviewer, Meeting meeting) {
        if(! candidate.isEmailNotiEnabled()){
            return;
        }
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
        var meetingToResponse = meetingMapper.meetingToResponse(meeting);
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
            Field field = ReflectionUtils.findField(Meeting.class, key);
            if (!Objects.isNull(field)) {
                field.setAccessible(true);
                Class<?> type = field.getType();
                if (type.equals(LocalDate.class)) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                    value = LocalDate.parse((String) value, formatter);
                } else if(type.equals(LocalTime.class)){
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                    value = LocalTime.parse((String) value, formatter);
                } else if (type.equals(MeetingStatus.class)){
                    value = MeetingStatus.valueOf((String) value);
                } else if (type.equals(InterviewType.class)){
                    value = InterviewType.valueOf((String) value);
                }
                ReflectionUtils.setField(field, meeting, value);
            }
        });
        if (fields.containsKey("interviewerId")) {
            Long interviewerId = (Long) fields.get("interviewerId");
            var interviewer = userRepository.findById(interviewerId)
                    .orElseThrow(() -> new ResourceNotFoundException("Interviewer not found with id=" + interviewerId));
            meeting.setInterviewer(interviewer);
        }
        if (fields.containsKey("candidateId")) {
            Long candidateId = (Long) fields.get("candidateId");
            var candidate = userRepository.findById(candidateId)
                    .orElseThrow(() -> new ResourceNotFoundException("Interviewer not found with id=" + candidateId));
            meeting.setInterviewer(candidate);
        }

        // Update to database
        Meeting updatedMeeting = meetingRepository.save(meeting);

        // send meeting's information after created
        User userCandidate = userRepository.getReferenceById(meeting.getCandidate().getId());
        User userInterviewer = userRepository.getReferenceById(meeting.getInterviewer().getId());
        mailMeetingInfo(userCandidate, userInterviewer, meeting);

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
                .orElseThrow(() -> new ResourceNotFoundException("Meeting not found with id=" + id));
        meetingRepository.delete(meeting);
        var applicationId = meeting.getApplication().getId();
        Application application = applicationRepository.findById(applicationId).orElseThrow(
                () -> new ResourceNotFoundException("Application not found id=" + id)
        );
        application.setStatus(ApplicationStatus.REJECTED);
        applicationRepository.save(application);
        return true;
    }

    @Override
    public ResponseTemplate<String> addQuestionSheetToMeeting(
            QuestionSheet questionSheet
    ) {
        Meeting meeting = meetingRepository.findById(questionSheet.getMeetingId())
                .orElseThrow(() -> new ResourceNotFoundException("Meeting not found with id=" + questionSheet.getMeetingId()));
        List<MeetingQuestion> questions = questionSheet.getQuestions()
                .stream()
                .map(questionMapper::toMeetingQuestion)
                .toList();
        meetingQuestionRepository.saveAll(questions);
        return ResponseTemplate.<String>builder()
            .code(HttpStatus.OK.value())
            .messages("Successfully")
            .data("Question-sheet Added Successfully")
            .build();
    }
    @Override
    public ResponseTemplate<MeetingQuestionDto> addMeetingQuestion(Long meetingId, Long questionId,
                                                                   String note, Integer mark) {

        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Meeting cannot found with id=" + meetingId));

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Question cannot found with id=" + questionId));
        MeetingQuestionId id = new MeetingQuestionId(questionId, meetingId);
        meetingQuestionRepository.save(new MeetingQuestion(id, question, meeting, note, mark));

        var response = new MeetingQuestionDto(questionId, questionMapper.toQuestionDto(question), note, mark);
        return ResponseTemplate.<MeetingQuestionDto>builder()
                .code(HttpStatus.OK.value())
                .messages("Successfully")
                .data(response)
                .build();
    }

}


