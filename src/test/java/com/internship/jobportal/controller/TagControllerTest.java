package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.dto.template.PaginatedResponseTemplate;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.User;
import com.internship.jobportal.service.TagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MockMvcBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class TagControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private TagService tagService;

    @Autowired
    private TestRestTemplate template;

//    @BeforeEach
//    private void setup() {
//        template = template.withBasicAuth("fonku02", "Fonku2410");
//    }

    @BeforeEach
    private void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Operation(summary = "Get Tag by ID test", description = "Integration test to get tag by ID",
        responses = {
            @ApiResponse(
                responseCode = "200", description = "Tag Retrieved"
            ),
            @ApiResponse(
                responseCode = "404", description = "Tag not found/not the same with expected result"
            )
        }
    )
    @Test
    @WithMockUser(roles = {"RECRUITER"})
    void testGetTagById() throws Exception {
//        ResponseEntity<TagDto> response = template.getForEntity("/api/v1/tags/3", TagDto.class);
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        TagDto tag = response.getBody();
//        assertNotNull(tag);
//        assertEquals("JavaScript", tag.getName());

        mockMvc.perform(get("/api/v1/tags/{id}", new Object[] {3L}))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.id").value(3L))
            .andExpect(jsonPath("$.data.name").value("JavaScript"));
    }

    @Test
    @WithMockUser(roles = {"RECRUITER"})
    void testGetTags() throws Exception {
        mockMvc.perform(get("/api/v1/tags")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = {"RECRUITER"})
    void testGetTagsByKeyword() throws Exception {
        mockMvc.perform(get("/api/v1/tags?keyword=Python")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());
    }
}