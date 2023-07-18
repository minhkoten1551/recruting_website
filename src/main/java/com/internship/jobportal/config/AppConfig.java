package com.internship.jobportal.config;


import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.dto.auth.SimpleRoleDto;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class AppConfig {

    private final UserRepository userRepository;

//    @Value("${application.security.default-user.admin}")
//    private String defaultAdmin;
    @Bean
    public UserDetailsService userDetailsService() {
        return (email) -> userRepository.findByEmailOrUsername(email, email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        authProvider.setHideUserNotFoundExceptions(false);
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager(); // use default one from the Spring security
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

//    @Bean
//    public CommandLineRunner defaultAccounts(
//            AuthenticationService authService
//    ) {
//        return args -> {
//            var root = RegisterRequest.builder()
//                    .firstName("Thanh")
//                    .lastName("Le")
//                    .username("admin")
//                    .password("Thanh1102")
//                    .email("lccongthanh1102@gmail.com")
//                    .gender("MALE")
//                    .roles(Set.of(new SimpleRoleDto("ADMIN")))
//                    .build();
//            authService.register(root, true);
//        };
//    }
}
