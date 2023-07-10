package com.intership.jobportal.service;

import com.intership.jobportal.model.auth.Token;
import com.intership.jobportal.repository.auth.TokenRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogoutService implements LogoutHandler {

    private final TokenRepository tokenRepository;

    @Override
    public void logout(
        HttpServletRequest request,
        HttpServletResponse response,
        Authentication authentication) {
        final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        final String jwt;
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return; // do nothing
        }
        jwt = authHeader.substring(7);
        Token savedToken = tokenRepository.findByToken(jwt)
            .orElse(null);
        if (savedToken != null) {
            savedToken.setRevoked(true);
            savedToken.setExpired(true);
            tokenRepository.save(savedToken);
        }

    }
}
