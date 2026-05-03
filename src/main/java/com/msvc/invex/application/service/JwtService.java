package com.msvc.invex.application.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.NoArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.msvc.invex.application.entrypoints.dto.JwtAuthenticationException;

import java.util.Date;

import javax.crypto.SecretKey;

@Service
@NoArgsConstructor
public class JwtService {

	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.expiration}")
	private long expiration;

	public String generateToken(String username) {
		SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());

		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(key, SignatureAlgorithm.HS256).compact();
	}

	public void validateToken(String token) {
		try {
			SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
			Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);

		} catch (ExpiredJwtException e) {
			throw new JwtAuthenticationException("Token expirado");
		} catch (MalformedJwtException e) {
			throw new JwtAuthenticationException("Token inválido");
		} catch (Exception e) {
			throw new JwtAuthenticationException("Error al validar el token");
		}
	}

}