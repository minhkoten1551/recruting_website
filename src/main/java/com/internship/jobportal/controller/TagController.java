package com.internship.jobportal.controller;

import com.internship.jobportal.service.TagService;
import com.internship.jobportal.dto.TagDto;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    @GetMapping("/search")
    public ResponseEntity<List<TagDto>> searchTag(@RequestParam(value = "name", required = false) String name) {
        if (name == null) {
            return ResponseEntity.ok(tagService.getTags());
        } else {
            List<TagDto> tags = tagService.getTagsByName(name);
            return ResponseEntity.ok(tags);
        }
    }

    @PostMapping
    public ResponseEntity<TagDto> createTag(@RequestBody TagDto tag) {
        TagDto createdTag = tagService.createTagByName(tag);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTag);
    }
}
