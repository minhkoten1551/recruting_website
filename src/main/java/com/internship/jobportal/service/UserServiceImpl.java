package com.internship.jobportal.service;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.repository.auth.UserRepository;
import java.util.Optional;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public void createAccount(User user) {
        User existingAccount = userRepository.findByUsername(user.getUsername());
        if (existingAccount != null) {
            throw new RuntimeException("Username is already taken.");
        }
        user.setActive(true);
        userRepository.save(user);
    }

    @Override
    public void deactivateAccount(Long id) {
        Optional<User> optionalAccount = userRepository.findById(id);
        if (!optionalAccount.isPresent()) {
            throw new RuntimeException("Account not found.");
        }
        User account = optionalAccount.get();
        account.setActive(false);
        userRepository.save(account);
    }

    @Override
    public void deleteAccount(Long id) {
        Optional<User> optionalAccount = userRepository.findById(id);
        if (!optionalAccount.isPresent()) {
            throw new RuntimeException("Account not found.");
        }
        userRepository.delete(optionalAccount.get());
    }

    @Override
    public boolean accountHasRole(Long id, String roleName) {
        Optional<User> optionalAccount = userRepository.findById(id);
        if (!optionalAccount.isPresent()) {
            throw new RuntimeException("Account not found.");
        }
        User account = optionalAccount.get();
        Set<Role> roles = account.getRoles();
        for (Role role : roles) {
            if (role.getName().equals(roleName)) {
                return true;
            }
        }
        return false;
    }
}

