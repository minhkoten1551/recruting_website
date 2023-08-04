package com.internship.jobportal.dto.auth;

import com.internship.jobportal.model.contanst.Action;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PermissionDto {
    private String resource;
    private List<Action> actions;
}
