package com.internship.jobportal.service;

<<<<<<< HEAD
import com.internship.jobportal.model.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    void createAccount(User user);
    void deactivateAccount(Long id);
    void deleteAccount(Long id);

    boolean accountHasRole(Long id, String roleName);
}
=======
import com.internship.jobportal.dto.AccountDto;
import com.internship.jobportal.exception.ResourceNotFoundException;
import com.internship.jobportal.mapper.UserMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.auth.UserRepository;

import java.util.NoSuchElementException;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Autowired
    public UserService(UserRepository userRepository,
        UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public AccountDto getUserById(Long id) {
        /*Optional<User> optionalUser = userRepository.findById(id);
        return optionalUser.orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));*/
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User not found with id: %s".formatted(id)
            ));
        return userMapper.toUserDto(user);
    }

    public User getUserByUsername(String username) {
        Optional<User> optionalUser = userRepository.findByUsername(username);
        return optionalUser.orElseThrow(() -> new NoSuchElementException("User not found with username: " + username));
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

}
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
