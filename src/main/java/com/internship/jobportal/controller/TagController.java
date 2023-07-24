package com.internship.jobportal.controller;

import com.internship.jobportal.service.TagService;
import com.internship.jobportal.dto.TagDto;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;
    private static final Logger logger = LoggerFactory.getLogger(TagController.class);


    @GetMapping
    public ResponseEntity<List<TagDto>> getTags() {
        List<TagDto> tags = tagService.getTags();
        logger.info(tags.toString());
        return ResponseEntity.ok(tags);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TagDto> getTagById(@PathVariable Long id) {
        TagDto tag = tagService.getTagById(id);
        return ResponseEntity.ok(tag);
    }

    @PostMapping(headers = HttpHeaders.AUTHORIZATION)
    public ResponseEntity<TagDto> createTag(@RequestBody String tagName) {
        TagDto createdTag = tagService.createTagByName(tagName);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTag);
    }
}
