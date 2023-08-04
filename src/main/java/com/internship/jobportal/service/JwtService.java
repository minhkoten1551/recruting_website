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

    /**
     * Shortcut function to generate an access token
     * The method uses generateToken under the hood
     * @param userDetails mandatory user credentials
     * @return a JWT token
     */
    String generateAccessToken(UserDetails userDetails);
    /**
     * Shortcut function to generate a refresh token
     * The method uses generateToken under the hood
     * @param userDetails mandatory user credentials
     * @return a JWT token
     */
    String generateRefreshToken(UserDetails userDetails);
    /**
     * Generate a token with user claims and expiration time for the token only
     *
     * @param userDetails mandatory user detail to authenticate the token
     * @param expiration lifetime of the token
     * @return a JWT token
     */
    String generateToken(UserDetails userDetails, Long expiration);

    /**
     * Generate a token with user claims (mandatory and optional ones), and token lifetime
     * @param extraClaims any further claims to verify the user
     * @param userDetails mandatory user detail to authenticate the token
     * @param expiration lifetime of the token
     * @return a JWT token
     */
    String generateToken(
            Map<String, Object> extraClaims,
            UserDetails userDetails,
            Long expiration
    );
    /**
     * Validity check for a token
     *
     * @param userDetails user to be authenticated
     * @param token JWT to prove the user
     * @return if the user credentials are valid (email matched), the token has not expired, and the token also is not
     */
    boolean isTokenValid(UserDetails userDetails, String token)
            throws BadCredentialsException, ExpiredJwtException;
}
