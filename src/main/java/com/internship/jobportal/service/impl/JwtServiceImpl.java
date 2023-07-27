package com.internship.jobportal.service.impl;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Token;
import com.internship.jobportal.repository.auth.TokenRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.JwtService;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
@RequiredArgsConstructor
@Service
@Primary
public class JwtServiceImpl implements JwtService {
    @Value("${application.security.jwt.secret-key}")
    private String SECRET_KEY;
    @Value("${application.security.jwt.expiration}")
    private Long jwtExpiration;
    @Value("${application.security.jwt.refresh-token.expiration}")
    private Long refreshExpiration;

    private final UserRepository userRepository;
    private final TokenRepository tokenRepository;

    // Retrieve username from token
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Extract a certain claim --- Generic function
    public <T> T extractClaim(String token, Function<Claims, T> claimResolver){
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignInKey()) // Sign in key is the private key used to sign the token
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Generate new token without extraClaims
    public String generateToken(UserDetails userDetails) {
        return generateToken(userDetails, jwtExpiration);
    }

    public String generateRefreshToken(UserDetails userDetails) {
        return generateToken(userDetails, refreshExpiration);
    }

    public String generateToken(UserDetails userDetails, Long expiration) {
        return generateToken(new HashMap<String, Object>(), userDetails, expiration);
    }

    // Generate new token with extraClaims
    public String generateToken(
            Map<String, Object> extraClaims,
            UserDetails userDetails,
            Long expiration
    ) {
        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Validity check for a token
     *
     * @param userDetails user to be authenticated
     * @param token JWT to prove the user
     * @return if the user credentials are valid (email matched), the token has not expired, and the token also is not
     */
    public boolean isTokenValid(UserDetails userDetails, String token) {
        final String username = extractUsername(token);
        User user = userRepository.findByEmailOrUsername(username, username)
                .orElseThrow(() -> new BadCredentialsException("Cannot find an user identified with " + username));
        return (user.getUsername().equals(userDetails.getUsername()))
                && !isExpiredToken(token);
    }

    private boolean isExpiredToken(String token) {
        if(extractExpiration(token).before(new Date())){
            Token savedToken = tokenRepository.findByToken(token)
                    .orElseThrow(() -> new UnsupportedJwtException("Unknown Token"));
            savedToken.setExpired(true);
            return true;
        }
        return false;
    }

    private Date extractExpiration(String token){
        return extractClaim(token, Claims::getExpiration);
    }
}
