package com.internship.jobportal.service;

import com.internship.jobportal.model.User;

public interface UserServicePhi {
    void createAccount(User user);
    void deactivateAccount(Long id);
    void deleteAccount(Long id);

    boolean accountHasRole(Long id, String roleName);

    void createNewAccount(User newUser);
}
