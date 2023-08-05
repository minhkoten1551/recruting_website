package com.internship.jobportal.controller;

import com.internship.jobportal.dto.auth.PermissionDto;
import com.internship.jobportal.model.contanst.Action;
import com.internship.jobportal.service.PermissionService;
import java.util.ArrayList;
import java.util.List;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@WithMockUser(username = "fonku02", password = "Fonku2410", roles = "ADMIN")
class PermissionControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private PermissionService permissionService;

    @Test
    @WithMockUser
    void testGetSystemPermissions() throws Exception {
        List<PermissionDto> permissions = new ArrayList<>();
        permissions.add(new PermissionDto("resource1", List.of(Action.WRITE, Action.READ)));
        permissions.add(new PermissionDto("resource2", List.of(Action.UPDATE, Action.DELETE)));

        Mockito.when(permissionService.getSystemPermissions())
            .thenReturn(permissions);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/system/permissions"))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.data", Matchers.hasSize(2)))
            .andExpect(
                MockMvcResultMatchers.jsonPath("$.data[0].resource", Matchers.is("resource1")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data[0].actions", Matchers.hasSize(2)))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data[0].actions[0]", Matchers.is("WRITE")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data[0].actions[1]", Matchers.is("READ")))
            .andExpect(
                MockMvcResultMatchers.jsonPath("$.data[1].resource", Matchers.is("resource2")))
            .andExpect(MockMvcResultMatchers.jsonPath("$.data[1].actions", Matchers.hasSize(2)))
            .andExpect(
                MockMvcResultMatchers.jsonPath("$.data[1].actions[0]", Matchers.is("UPDATE")))
            .andExpect(
                MockMvcResultMatchers.jsonPath("$.data[1].actions[1]", Matchers.is("DELETE")));
    }
}