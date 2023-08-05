package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;

import com.internship.jobportal.service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@WithMockUser(username = "fonku02", password = "Fonku2410", roles = "ADMIN")
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountService accountService;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    private void setup(){
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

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