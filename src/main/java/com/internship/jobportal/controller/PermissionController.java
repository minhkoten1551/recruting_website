package com.internship.jobportal.controller;

import com.internship.jobportal.dto.PermissionDto;
import com.internship.jobportal.model.auth.Permission;
import com.internship.jobportal.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.tree.pattern.ParseTreePattern;
import org.apache.coyote.Response;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/permissions")
@RequiredArgsConstructor
public class PermissionController {
    private final PermissionService permissionService;

    @GetMapping
    public ResponseEntity<List<PermissionDto>> getSystemPermissions() {
        return ResponseEntity.ok(permissionService.getSystemPermissions());
    }
}
