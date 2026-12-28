package com.arkm.config;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.expiration}")
	private long expiration;

	// Generate signing key
	private SecretKey getSigningKey() {

		byte[] keyBytes = Decoders.BASE64.decode(secret);

		return Keys.hmacShaKeyFor(keyBytes);
	}

	
	
	
	
	
	// Generate JWT token
	public String generateToken(String email, String role, Integer userId) {

		return Jwts.builder().subject(email).claim("role", role).claim("userId", userId).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + expiration)).signWith(getSigningKey()).compact();
	}

	// Extract email from token
	public String extractEmail(String token) {

		return extractAllClaims(token).getSubject();
	}

	// Extract role from token
	public String extractRole(String token) {

		return extractAllClaims(token).get("role", String.class);
	}

	// Extract user ID from token
	public Integer extractUserId(String token) {

		return extractAllClaims(token).get("userId", Integer.class);
	}

	// Validate and extract token claims
	private Claims extractAllClaims(String token) {

		return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
	}

	// Check token validity
	public boolean isTokenValid(String token, String email) {

		try {

			String tokenEmail = extractEmail(token);

			return tokenEmail.equals(email) && extractAllClaims(token).getExpiration().after(new Date());

		} catch (Exception e) {

			return false;
		}
	}
}
