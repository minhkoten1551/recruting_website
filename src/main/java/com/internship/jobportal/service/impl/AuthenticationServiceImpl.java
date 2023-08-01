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
import com.internship.jobportal.repository.UserVerifyRepository;
import com.internship.jobportal.repository.auth.RoleRepository;
import com.internship.jobportal.repository.auth.TokenRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.AuthenticationService;
import com.internship.jobportal.service.EmailService;
import com.internship.jobportal.service.CloudinaryService;
import com.internship.jobportal.service.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.WebRequest;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@RequiredArgsConstructor
@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserRepository userRepository;
    private final UserVerifyRepository userVerifyRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final TokenRepository tokenRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final EmailService emailService;

    @Transactional
    public ResponseTemplate<AuthenticationResponse> register(RegisterRequest request, boolean isInternal) {
        User user = userMapper.toUser(request, roleRepository);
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

        // Send verify email
        emailService.sendVerify(user);

        var refreshToken = jwtService.generateRefreshToken(user);
        saveTokenAndUser(jwtToken, savedUser);
        var auth = AuthenticationResponse.builder()
                .token(jwtToken)
                .refreshToken(refreshToken)
                .account(userMapper.toUserDto(savedUser))
                .profile(userMapper.toProfileDto(savedUser))
                .build();
        return ResponseTemplate.<AuthenticationResponse>builder()
                .code(HttpStatus.CREATED.value())
                .messages("Successfully Registered")
                .data(auth)
                .build();
    }
    private void saveTokenAndUser(String jwtToken, User user) {
        var token = Token.builder()
                .token(jwtToken)
                .user(user)
                .type(TokenType.BEARER)
                .build();
        tokenRepository.save(token);
    }

    public ResponseTemplate<AuthenticationResponse> authenticate(AuthenticationRequest request) {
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

        var auth =  AuthenticationResponse.builder()
                .token(jwtToken)
                .refreshToken(refreshToken)
                .account(userMapper.toUserDto(user))
                .profile(userMapper.toProfileDto(user))
                .build();
        return ResponseTemplate.<AuthenticationResponse>builder()
                .code(HttpStatus.OK.value())
                .messages("Login Successfully")
                .data(auth)
                .build();
    }

    public Optional<AuthenticationResponse> refreshToken(WebRequest request) {
        final String authHeader = request.getHeader(AUTHORIZATION);
        final String emailOrUsername;
        final String refreshToken;
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return Optional.empty();
        }
        refreshToken = authHeader.substring(7);
        try {
            emailOrUsername = jwtService.extractUsername(refreshToken);
            if (emailOrUsername != null) {
                User userDetails = userRepository.findByEmailOrUsername(emailOrUsername, emailOrUsername)
                        .orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));
                if (jwtService.isTokenValid(userDetails, refreshToken)) {
                    var accessToken = jwtService.generateToken(userDetails);
                    revokeAllUserTokens(userDetails);
                    saveTokenAndUser(accessToken, userDetails);
                    var authResponse = AuthenticationResponse.builder()
                            .token(accessToken)
                            .refreshToken(refreshToken)
                            .build();
                    return Optional.of(authResponse);
                } else {
                    throw new JwtException("Invalid token");
                }
            }
        } catch (Exception e) {
            throw new CredentialsExpiredException("Invalid Jwt", e);
        }
        return Optional.empty();
    }

    private void revokeAllUserTokens(User user) {
        List<Token> validTokens = tokenRepository.findTokensByUser(user.getId());
        if (validTokens.isEmpty()) {
            return;
        }
        validTokens.forEach(t -> {
            t.setExpired(true);
            t.setRevoked(true);
        });
        tokenRepository.saveAll(validTokens);
    }

    public boolean verify(String username){
        var user = userVerifyRepository.findByUsername(username);
        if(user == null||user.isEnabled()){
            return false;
        } else {
            user.setEnabled(true);
            userRepository.save(user);
            return true;
        }
    }

}
