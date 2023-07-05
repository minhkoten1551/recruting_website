package com.intership.jobportal.auth;

import com.intership.jobportal.model.Token;
import com.intership.jobportal.model.TokenType;
import com.intership.jobportal.model.User;
import com.intership.jobportal.repository.TokenRepository;
import com.intership.jobportal.repository.UserRepository;
import com.intership.jobportal.service.JwtService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.WebRequest;

import java.io.IOException;
import java.util.Optional;

import static com.intership.jobportal.model.Role.ROLE_USER;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final TokenRepository tokenRepository;
    public AuthenticationResponse register(RegisterRequest request) {
        var user = User.builder()
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .role(ROLE_USER) //TODO fix this line, it is a hardcoded line to prevent nullPointerException
            .build();
        var jwtToken = jwtService.generateToken(user);
        var savedUser = userRepository.save(user);
        var refreshToken = jwtService.generateRefreshToken(user);
        saveTokenAndUser(jwtToken, savedUser);

        return AuthenticationResponse.builder()
            .token(jwtToken)
            .refreshToken(refreshToken)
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
                request.getEmail(),
                request.getPassword()
            )
        );
        var user = userRepository.findByEmail(request.getEmail())
            .orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        var refreshToken = jwtService.generateRefreshToken(user);

        revokeAllUserTokens(user);
        saveTokenAndUser(jwtToken, user);

        return AuthenticationResponse.builder()
            .token(jwtToken)
            .refreshToken(refreshToken)
            .build();
    }

    public Optional<AuthenticationResponse> refreshToken(WebRequest request) throws IOException {
        final String authHeader = request.getHeader(AUTHORIZATION);
        final String userEmail;
        final String refreshToken;
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return Optional.empty();
        }
        refreshToken = authHeader.substring(7);
        userEmail = jwtService.extractUsername(refreshToken);
        if(userEmail != null) {
            UserDetails userDetails = userRepository.findByEmail(userEmail)
                .orElseThrow(); //TODO add exception for this scenario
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

    private void revokeAllUserTokens(User user){
        List<Token> validTokens = tokenRepository.findAllValidTokensByUser(user.getId());
        if (validTokens.isEmpty()) {
            return;
        }
        validTokens.forEach( t -> {
            t.setExpired(true);
            t.setRevoked(true);
        });
        tokenRepository.saveAll(validTokens);
    }
}
