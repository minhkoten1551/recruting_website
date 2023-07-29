package com.internship.jobportal.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
<<<<<<< HEAD
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
<<<<<<< HEAD
=======
import org.springframework.beans.factory.annotation.Autowired;
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
import org.springframework.beans.factory.annotation.Value;
=======
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.function.Function;

<<<<<<< HEAD
@Service
@RequiredArgsConstructor
public class JwtService {
    @Value("${application.security.jwt.secret-key}")
    private String SECRET_KEY;
    @Value("${application.security.jwt.expiration}")
    private Long jwtExpiration;
    @Value("${application.security.jwt.refresh-token.expiration}")
    private Long refreshExpiration;
<<<<<<< HEAD
=======
    @Autowired
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
    private final UserRepository userRepository;

=======
public interface JwtService {
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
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
