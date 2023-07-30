package com.internship.jobportal.service.impl;

import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.EmailService;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class EmailServiceImpl implements EmailService {
    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private MeetingRepository meetingRepository;

    @Autowired
    private UserRepository userRepository;


    @Override
    public void sendMail(String email){
        List<Meeting> meetingList = meetingRepository.getMeetingByCandidateEmail(email);

        if (!meetingList.isEmpty()) {
            for (Meeting meeting : meetingList) {
                sendInfo(email, meeting.getTitle(), meeting.getPosition(),
                        meeting.getDate(), meeting.getOfficeLocation().getOfficeName(), String.valueOf(meeting.getType()),
                        meeting.getMeetingLink(), meeting.getStartHour(), meeting.getEndHour());
            }
        } else {
            throw new ResourceNotFoundException("Email " + email + " cannot be found!");
        }
    }

    @Override
    public void sendMeetingInfoById(Long id) {
        List<Meeting> meetingList = meetingRepository.getMeetingById(id);

        if (!meetingList.isEmpty()) {
            for (Meeting meeting : meetingList) {
                sendInfo(meeting.getCandidate().getEmail(), meeting.getTitle(),
                        meeting.getPosition(), meeting.getDate(), meeting.getOfficeLocation().getOfficeName(),
                        String.valueOf(meeting.getType()), meeting.getMeetingLink(),
                        meeting.getStartHour(), meeting.getEndHour());
            }
        } else {
            throw new ResourceNotFoundException("Id " + id + "cannot be found!");
        }
    }

    private void sendInfo(String emailAddress, String title, String position, LocalDate date, String officeLocation,
                          String type, String meetingLink, LocalTime startHour, LocalTime endHour) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();

            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom(" ");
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

    @Override
    public void sendVerify(User user) {
        try {
            String email = user.getEmail();
            var userEmail = userRepository.findByEmail(email)
                    .orElseThrow(() -> new ResourceNotFoundException("Email not found"));
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
            helper.setFrom(" ");
            helper.setTo(String.valueOf(userEmail));
            helper.setSubject("Account Validation");
            helper.setText("To confirm your account, please click here : " + "\n"
                    + "http://localhost:8080/api/v1/auth/verify?code=" + user.getUsername());
            mailSender.send(mimeMessage);

            System.out.println("Email sent successfully");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}