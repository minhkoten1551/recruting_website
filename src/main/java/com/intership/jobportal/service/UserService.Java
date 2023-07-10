package com.intership.jobportal.service;

import com.intership.jobportal.dto.UserDto;
import com.intership.jobportal.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final BCryptPasswordEncoder passwordEncoder;
    @Autowired
    public UserService(UserRepository userRepository,ModelMapper modelMapper, BCryptPasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;}
    @Transactional
    public Optional <User> findUserByEmail(String email) {return userRepository.findUserByEmail(email);}

    public static boolean userExists(String email){
        return findUserByEmail(email).isPresent();
    }
    @Transactional
    public User save(User user){
        return userRepository.save(user);
    }
    public User register(UserDto userDto){
        //password encryption
        String password =  passwordEncoder.encode(userDto.getPassword());
        userDto.setPassword(password);

        User user = new User();
        //enable new user
        user.isEnabled();
        //map userdto to user
        modelMapper.map(userDto, user);
        return save(user);
    }
    public boolean login(String email, String password){
        Optional<User> userOptional = findUserByEmail(email);
        if (userOptional.isPresent()){
            User user = userOptional.get();
            return passwordEncoder.matches(password, user.getPassword());
        }
        return false;
    }
}
