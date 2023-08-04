//package com.internship.jobportal.controller;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import com.internship.jobportal.dto.auth.AuthenticationResponse;
//import com.internship.jobportal.dto.auth.RegisterRequest;
//import com.internship.jobportal.dto.template.ResponseTemplate;
//import java.util.Set;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
//import org.springframework.boot.test.web.client.TestRestTemplate;
//import org.springframework.http.ResponseEntity;
//
//@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
//class AuthenticationControllerTest {
//
//    @Autowired
//    private TestRestTemplate template;
//
//    @Test
//    void testRegister() {
//        RegisterRequest request = new RegisterRequest("fonku24", "phucminhkhang19@gmail.com", "Fonku2002", Set.of("admin"));
//
//        ResponseEntity<ResponseTemplate<AuthenticationResponse>> response = template.postForEntity("/api/v1/auth/register", request, ResponseTemplate.class);
//    }
//
//    @Test
//    void testAuthenticate() {
//    }
//}