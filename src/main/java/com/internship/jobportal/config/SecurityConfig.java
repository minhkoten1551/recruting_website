package com.internship.jobportal.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.exception.ErrorDetail;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.http.entity.ContentType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;

import static org.springframework.http.HttpMethod.*;


@EnableWebSecurity
@EnableMethodSecurity
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;
    private final LogoutHandler logoutHandler;
    private final Jackson2ObjectMapperBuilder jsonBuilder;
    @Bean
    public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/swagger-ui/**", "/javainuse-openapi/**", "/v3/api-docs/**").permitAll()
                        // Authentication
                        .requestMatchers("/api/v1/auth/refresh").permitAll()
                            .requestMatchers("/api/v1/auth/**").permitAll()
                        // User account and Profile
                        .requestMatchers("/api/v1/accounts/recruiters/**","/api/v1/accounts/admins/**" ).hasAnyRole("ADMIN")
                        .requestMatchers("/api/v1/accounts/**").hasAnyRole("ADMIN", "RECRUITER")
                        // profiles
                        .requestMatchers("/api/v1/profile/**").authenticated()
                        // Security management
                        .requestMatchers("api/v1/permissions/**", "api/v1/roles/**").hasRole("ADMIN")
                        // Meetings
                        .requestMatchers("/api/v1/meetings/*/questions/**").hasAnyRole("INTERVIEWER", "RECRUITER")
                        .requestMatchers(GET,"/api/v1/meetings/**").hasAuthority("meeting::read")
                            .requestMatchers(PATCH,"/api/v1/meetings/**").hasAuthority("meeting::update")
                            .requestMatchers(PUT, "/api/v1/meetings/**").hasAuthority("meeting::update")
                            .requestMatchers(DELETE, "/api/v1/meetings/**").hasAuthority("meeting::delete")
                            .requestMatchers(POST, "/api/v1/meetings/**").hasAuthority("meeting::write")
                        // Job Posts
                        .requestMatchers(GET, "/api/v1/job-posts/**").permitAll()
                            .requestMatchers(PATCH,"/api/v1/job-posts/**").hasAuthority("jobPost::update")
                            .requestMatchers(PUT, "/api/v1/job-posts/**").hasAuthority("jobPost::update")
                            .requestMatchers(DELETE, "/api/v1/job-posts/**").hasAuthority("jobPost::delete")
                            .requestMatchers(POST, "/api/v1/job-posts/**").hasAuthority("jobPost::write")
                        // Applications
                        .requestMatchers(GET, "/api/v1/applications/**").hasAuthority("application::read")
                            .requestMatchers(PUT, "/api/v1/applications/**").hasAuthority("application::write")
                            .requestMatchers(DELETE, "/api/v1/applications/**").hasAuthority("application::delete")
                        // Tags
                        .requestMatchers(GET, "/api/v1/tags/**").authenticated()
                            .requestMatchers("/api/v1/tags/**").hasAnyRole("ADMIN", "RECRUITER")
                        // Resumes
                        .requestMatchers(GET, "/api/v1/resumes/**").hasAnyRole("RECRUITER", "ADMIN", "CANDIDATE", "INTERVIEWER")
                            .requestMatchers("/api/v1/resumes/**").hasAnyRole("CANDIDATE", "ADMIN")
                        // Other endpoints
                        .anyRequest().permitAll()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(exception -> exception.accessDeniedHandler(customAccessDeniedHandler()))
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/api/v1/logout", GET.name()))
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
    public CorsConfigurationSource corsConfigurationSource() {
        final CorsConfiguration configuration = new CorsConfiguration();
        configuration.addAllowedOriginPattern("*");
        configuration.setAllowedMethods(Arrays.asList("HEAD",
                "GET", "POST", "PUT", "DELETE", "PATCH"));
        configuration.setAllowCredentials(Boolean.TRUE);
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Cache-Control", "Content-Type"));
        final var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public AccessDeniedHandler customAccessDeniedHandler() {
        return new AccessDeniedHandler(){
            @Override
            public void handle(
                    HttpServletRequest request,
                    HttpServletResponse response,
                    AccessDeniedException accessDeniedException
            ) throws IOException, ServletException {
                response.setStatus(HttpStatus.UNAUTHORIZED.value());
                response.setContentType("application/json");
                var errorDetail = ErrorDetail.<String>builder()
                        .errorCode("INSUFFICIENT_PERMISSION")
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .status(HttpStatus.FORBIDDEN)
                        .errors(request.getRemoteUser() + " is unauthorized to access this API")
                        .build();
                jsonBuilder.build().writeValue(response.getWriter(), errorDetail);
            }
        };
    }
}
