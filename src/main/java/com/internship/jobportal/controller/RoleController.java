package com.internship.jobportal.controller;

import com.internship.jobportal.dto.auth.RoleDto;
import com.internship.jobportal.dto.auth.SimpleRoleDto;
import com.internship.jobportal.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/roles")
public class RoleController {
    private final RoleService roleService;

    @GetMapping
    public ResponseEntity<List<RoleDto>> getSystemRoles() {
        return ResponseEntity.ok(roleService.getSystemRoles());
    }
}
