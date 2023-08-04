package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.security.test.context.support.WithMockUser;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@WithMockUser(username = "fonku02", password = "Fonku2410", roles = "ADMIN")
class AccountControllerTest {

    @Test
    void createInternalAcc() {
    }

    @Test
    void getAccounts() {
    }

    @Test
    void findAccount() {
    }

    @Test
    void deleteAccount() {
    }

    @Test
    void getAccountsByType() {
    }

    @Test
    void getApplications() {
    }
}