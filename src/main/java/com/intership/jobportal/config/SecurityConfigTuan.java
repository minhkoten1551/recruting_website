package com.intership.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@Configuration
public class SecurityConfig extends WebSecurityConfiguration {
    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public SecurityConfig(UserService userService){
        this.passwordEncoder = passwordEncoder();
        this.userService = userService; }

    @Bean
    public UserDetailsService userDetailsService(){
        return (UserDetailsService) email ->{
            Optional<User> user = userService.findUserByEmail(email);
            if(user.isEmpty()){
                throw new UsernameNotFoundException("No user found with email address" + email);
            }
            return user.get();
        };
    }
    @Bean
    public BCryptPasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    @Bean
    public UserDetailsService userService() {
        return (UserDetailsService) email -> {
            Optional<User> user = userService.findUserByEmail(email);
            if (user.isEmpty()) {
                throw new UsernameNotFoundException("No user found with email address: " + email);
            }
            return user.get();
        };
    }
}
