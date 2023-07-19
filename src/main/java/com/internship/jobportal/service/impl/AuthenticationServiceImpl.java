package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.ResponseTemplate;
import com.internship.jobportal.dto.auth.AuthenticationRequest;
import com.internship.jobportal.dto.auth.AuthenticationResponse;
import com.internship.jobportal.dto.auth.RegisterRequest;
import com.internship.jobportal.exception.ExistingException;
import com.internship.jobportal.exception.InvalidRoleException;
import com.internship.jobportal.mapper.UserMapper;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Token;
import com.internship.jobportal.model.contanst.TokenType;
import com.internship.jobportal.repository.auth.TokenRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AuthenticationService;
import com.internship.jobportal.service.JwtService;
import io.jsonwebtoken.ExpiredJwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.WebRequest;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@RequiredArgsConstructor
@Primary
@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final TokenRepository tokenRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;


    public ResponseTemplate<AuthenticationResponse> register(RegisterRequest request, boolean isInternal) {
        User user = userMapper.toUser(request);
        if (isInternal && user.getRoles().contains("Candidate")) {
            throw new InvalidRoleException("Candidate is not an internal account");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        String email = request.getEmail();
        if (userRepository.findByEmail(email).isPresent()) {
            throw new ExistingException("email", email);
        }
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new ExistingException("username", request.getUsername());
        }
        var jwtToken = jwtService.generateToken(user);

        User savedUser = userRepository.save(user);
        var refreshToken = jwtService.generateRefreshToken(user);
        saveTokenAndUser(jwtToken, savedUser);
        var auth = AuthenticationResponse.builder()
                .token(jwtToken)
                .refreshToken(refreshToken)
                .user(userMapper.toUserDto(savedUser))
                .build();
        return ResponseTemplate.<AuthenticationResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully Registered")
                .result(auth)
                .build();
    }

    private void saveTokenAndUser(String jwtToken, User user) {
        var token = Token.builder()
                .token(jwtToken)
                .revoked(false)
                .expired(false)
                .type(TokenType.BEARER)
                .user(user)
                .build();
        tokenRepository.save(token);
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmailOrUsername(),
                        request.getPassword()
                )
        );
        String usernameOrEmail = request.getEmailOrUsername();
        var user = userRepository.findByEmailOrUsername(usernameOrEmail, usernameOrEmail)
                .orElseThrow(() -> new BadCredentialsException("Cannot found the user account"));
        var jwtToken = jwtService.generateToken(user);
        var refreshToken = jwtService.generateRefreshToken(user);

        revokeAllUserTokens(user);
        saveTokenAndUser(jwtToken, user);

        return AuthenticationResponse.builder()
                .token(jwtToken)
                .refreshToken(refreshToken)
                .build();
    }

    public Optional<AuthenticationResponse> refreshToken(WebRequest request)
            throws IOException, BadCredentialsException, ExpiredJwtException {
        final String authHeader = request.getHeader(AUTHORIZATION);
        final String userEmail;
        final String refreshToken;
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return Optional.empty();
        }
        refreshToken = authHeader.substring(7);
        userEmail = jwtService.extractUsername(refreshToken);
        if (userEmail != null) {
            UserDetails userDetails = userRepository.findByEmailOrUsername(userEmail, userEmail)
                    .orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));
            if (jwtService.isTokenValid(userDetails, refreshToken)) {
                var accessToken = jwtService.generateToken(userDetails);
                var authResponse = AuthenticationResponse.builder()
                        .token(accessToken)
                        .refreshToken(refreshToken)
                        .build();
                return Optional.of(authResponse);
            }
        }
        return Optional.empty();
    }

    private void revokeAllUserTokens(User user) {
        List<Token> validTokens = tokenRepository.findAllValidTokensByUser(user.getId());
        if (validTokens.isEmpty()) {
            return;
        }
        validTokens.forEach(t -> {
            t.setExpired(true);
            t.setRevoked(true);
        });
        tokenRepository.saveAll(validTokens);
    }
}
