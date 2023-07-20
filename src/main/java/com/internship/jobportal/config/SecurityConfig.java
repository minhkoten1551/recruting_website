package com.internship.jobportal.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.exception.JwtAuthenticationEntryPoint;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.http.entity.ContentType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

import static org.springframework.security.web.util.matcher.RegexRequestMatcher.regexMatcher;


@EnableWebSecurity
@EnableMethodSecurity
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;
    private final LogoutHandler logoutHandler;


    @Bean
    public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf
                        .ignoringRequestMatchers("/swagger-ui/**")
                        .disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/refresh").authenticated()
                        // User must log in before log out or getting new access token using a refresh token
                        .requestMatchers(HttpMethod.GET, "/api/v1/meetings/**", "/api/v1/profile").permitAll()
                        .requestMatchers(regexMatcher("/api/v1/(accounts|permissions|roles)")).hasRole("ADMIN")
                        .anyRequest().permitAll()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider)
                .exceptionHandling(
                        exception -> exception.authenticationEntryPoint(jwtAuthenticationErrorHandler()))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .logout(logout -> logout
                        .logoutUrl("/api/v1/logout")
                                .addLogoutHandler(logoutHandler)
                                .logoutSuccessHandler((request, response, authentication) -> {
                                    var result = ResponseTemplate.<String>builder()
                                            .messages("Logout Successfully")
                                            .code(HttpStatus.OK.value())
                                            .build();
                                    response.setContentType(String.valueOf(ContentType.APPLICATION_JSON));
                                    response.setStatus(HttpStatus.OK.value());
                                    new ObjectMapper().writeValue(response.getOutputStream(), result);
                                    SecurityContextHolder.clearContext();
                                })
                );
        return http.build();
    }
    @Bean
    public AuthenticationEntryPoint jwtAuthenticationErrorHandler() {
        return new JwtAuthenticationEntryPoint();
    }
}
