package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PaginatedResponseTemplate;
import com.internship.jobportal.dto.PermissionDto;

import com.internship.jobportal.dto.post.JobPostResponse;
import com.internship.jobportal.service.PermissionService;
import lombok.RequiredArgsConstructor;

import org.hibernate.validator.constraints.Range;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/permissions")
@RequiredArgsConstructor
public class PermissionController {
    private final PermissionService permissionService;

    @GetMapping
    public ResponseEntity<List<PermissionDto>> getSystemPermissions(
//            @RequestParam(defaultValue = "1") @Range(min=1, max=10) int page,
//            @RequestParam(defaultValue = "10")@Range(min=1, max=50) int size
    ) {
        List<PermissionDto> permissionDtoList = permissionService.getSystemPermissions();
        return ResponseEntity.ok(permissionService.getSystemPermissions());
    }
}
