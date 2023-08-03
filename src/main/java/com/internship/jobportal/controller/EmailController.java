//package com.internship.jobportal.controller;
//
//import com.internship.jobportal.service.EmailService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RequiredArgsConstructor
//@RestController
//@RequestMapping("/api/v1/email")
//public class EmailController {
//    @Autowired
//    private EmailService emailService;
//
//    @PostMapping("/send")
//    public ResponseEntity<String> sendMail(@RequestParam(value = "address") String emailAddress){
//        emailService.sendMail(emailAddress);
//        return ResponseEntity.ok("Email has been sent successfully!");
//    }
//}