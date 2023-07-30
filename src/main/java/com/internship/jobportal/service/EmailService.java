package com.internship.jobportal.service;

import com.internship.jobportal.model.User;
import org.springframework.stereotype.Service;

@Service("emailService")
public interface EmailService {
    void sendMail(String emailAddress);

    void sendMeetingInfoById(Long id);

    void sendVerify(User user);
}
