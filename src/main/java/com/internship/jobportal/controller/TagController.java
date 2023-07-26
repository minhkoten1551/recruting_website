package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.service.TagService;
import com.internship.jobportal.dto.TagDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping
    public ResponseEntity<PaginatedResponseTemplate<List<TagDto>>> getTags(
        @RequestParam int page, @RequestParam int size) {
        PaginatedResponseTemplate<List<TagDto>> response = tagService.getTags(page, size);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseTemplate<TagDto>> getTagById(@PathVariable Long id) {
        ResponseTemplate<TagDto> response = tagService.getTagById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<TagDto> createTag(@RequestBody @Valid TagDto tag) {
        TagDto createdTag = tagService.createTag(tag);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTag);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTag(@PathVariable Long id) {
        boolean deleted = tagService.deleteTag(id);
        return ResponseEntity.ok("Tag deleted successfully");
    }
}
