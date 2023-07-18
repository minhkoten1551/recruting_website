package com.internship.jobportal.service;

import com.internship.jobportal.model.User;
import com.internship.jobportal.repository.auth.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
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
