package com.internship.jobportal.service;

import com.internship.jobportal.model.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    void createAccount(User user);
    void deactivateAccount(Long id);
    void deleteAccount(Long id);

    boolean accountHasRole(Long id, String roleName);
}
