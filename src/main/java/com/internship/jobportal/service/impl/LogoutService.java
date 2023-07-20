package com.internship.jobportal.service.impl;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Token;
import com.internship.jobportal.repository.auth.TokenRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LogoutService implements LogoutHandler {

    private final TokenRepository tokenRepository;

    @Override
    public void logout(
        HttpServletRequest request,
        HttpServletResponse response,
        Authentication authentication) {
        final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return; // do nothing
        }
        String jwt = authHeader.substring("bearer ".length());
        // If the user who prompt for logout is authenticated
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if ( auth != null) {
            User user = (User) auth.getPrincipal();
            List<Token> savedTokens = tokenRepository.findAllValidTokensByUser(user.getId());
            savedTokens.forEach(this::cleanUpToken);
        } else{
            tokenRepository.findByToken(jwt)
                    .ifPresent(this::cleanUpToken);
        }

    }
    private void cleanUpToken(Token savedToken){
        savedToken.setExpired(true);
        savedToken.setRevoked(true);
        tokenRepository.save(savedToken);
    }
}
