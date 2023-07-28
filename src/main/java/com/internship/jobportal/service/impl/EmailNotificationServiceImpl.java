//package com.internship.jobportal.service.impl;
//
//import com.internship.jobportal.exception.ResourceNotFoundException;
//import com.internship.jobportal.model.meeting.Meeting;
//import com.internship.jobportal.repository.MeetingRepository;
//import com.internship.jobportal.service.EmailNotificationService;
//import jakarta.mail.internet.MimeMessage;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.List;
//import lombok.RequiredArgsConstructor;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mail.javamail.MimeMessageHelper;
//import org.springframework.stereotype.Service;
//
//@RequiredArgsConstructor
//@Service
//public class EmailNotificationServiceImpl implements EmailNotificationService {
//    private final JavaMailSender mailSender;
//    private final MeetingRepository meetingRepository;
//
//    @Override
//    public void sendNotification(String emailAddress, String subject, String message) {
//        try {
//            MimeMessage mimeMessage = mailSender.createMimeMessage();
//
//            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
//            mimeMessageHelper.setFrom(" ");
//            mimeMessageHelper.setTo(emailAddress);
//            mimeMessageHelper.setSubject(subject);
//            mimeMessageHelper.setText(message + "\n" + message);
//
//            mailSender.send(mimeMessage);
//
//            System.out.println("Email sent successfully!");
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @Override
//    public void sendMeetingInfoByEmail(String email) {
//        List<Meeting> meetingList = meetingRepository.getMeetingByCandidateEmail(email);
//
//        if (!meetingList.isEmpty()) {
//            for (Meeting meeting : meetingList) {
//                sendInfo(email, meeting.getTitle(), meeting.getPosition(), meeting.getDate(),
//                    meeting.getOfficeLocation().getOfficeName(), String.valueOf(meeting.getType()),
//                    meeting.getMeetingLink(), meeting.getStartHour(), meeting.getEndHour());
//            }
//        } else {
//            throw new ResourceNotFoundException("Email " + email + " cannot be found!");
//        }
//    }
//
//    @Override
//    public void sendMeetingInfoById(Long id) {
//        List<Meeting> meetingList = meetingRepository.getMeetingById(id);
//
//        if (!meetingList.isEmpty()) {
//            for (Meeting meeting : meetingList) {
//                sendInfo(meeting.getCandidate().getEmail(), meeting.getTitle(),
//                    meeting.getPosition(), meeting.getDate(), meeting.getOfficeLocation().getOfficeName(),
//                        String.valueOf(meeting.getType()), meeting.getMeetingLink(),
//                    meeting.getStartHour(), meeting.getEndHour());
//            }
//        } else {
//            throw new ResourceNotFoundException("Id " + id + "cannot be found!");
//        }
//    }
//
//    private void sendInfo(String emailAddress, String title, String position, LocalDate date, String officeLocation,
//        String type, String meetingLink, LocalTime startHour, LocalTime endHour) {
//        try {
//            MimeMessage mimeMessage = mailSender.createMimeMessage();
//
//            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
//            mimeMessageHelper.setFrom("phongvugia@gmail.com");
//            mimeMessageHelper.setTo(emailAddress);
//            mimeMessageHelper.setSubject("Meeting Notification");
//            mimeMessageHelper.setText("This is your scheduled meeting: " + "\n"
//                + "Title: " + title + "\nPosition: " + position
//                + "\nDate: " + date + "\nLocation: " + officeLocation
//                + "\nTime: " + startHour + " - " + endHour
//                + "\nType: " + type
//                + "\nMeeting Link: " + meetingLink
//                + "\n\nPlease take note and be on time!");
//
//            mailSender.send(mimeMessage);
//
//            System.out.println("Email sent successfully!");
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
