package com.internship.jobportal.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.TagDto;
import com.internship.jobportal.service.TagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

@ExtendWith(SpringExtension.class)
@WebMvcTest(TagController.class)
class TagControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TagService tagService;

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
    void testGetTagById() throws Exception {
        TagDto tagDto = new TagDto(2L, "Python");

        when(tagService.getTagById(2L)).thenReturn( new ResponseTemplate<>(201, "Tag found", tagDto));

        mvc.perform(get("/api/v1/tags/2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data").exists())
            .andExpect(jsonPath("$.data.id").value(2L))
            .andExpect(jsonPath("$.data.name").value("Python"));
    }

    @Test
    void testGetTags() throws Exception{
        mvc.perform(get("api/v1/tags"))
            .andExpect(status().isOk());
    }
}