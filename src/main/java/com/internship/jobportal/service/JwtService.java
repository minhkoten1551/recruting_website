package com.internship.jobportal.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.function.Function;

public interface JwtService {
    // Retrieve username from token
    String extractUsername(String token);
    // Extract a certain claim --- Generic function
    <T> T extractClaim(String token, Function<Claims, T> claimResolver);
    // Generate new token without extraClaims
    String generateToken(UserDetails userDetails);
    String generateRefreshToken(UserDetails userDetails);
    String generateToken(UserDetails userDetails, Long expiration);
    // Generate new token with extraClaims
    String generateToken(
            Map<String, Object> extraClaims,
            UserDetails userDetails,
            Long expiration
    );
    // Authenticate a registered user with the given Jwt token
    boolean isTokenValid(UserDetails userDetails, String token)
            throws BadCredentialsException, ExpiredJwtException;
}
