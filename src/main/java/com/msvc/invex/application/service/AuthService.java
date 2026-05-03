package com.msvc.invex.application.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.msvc.invex.application.entrypoints.dto.AuthRequest;
import com.msvc.invex.application.entrypoints.dto.JwtAuthenticationException;

@Service
public class AuthService {

    @Value("${security.auth.username}")
    private String validUsername;

    @Value("${security.auth.password}")
    private String validPassword;

    private final JwtService jwtService;

    public AuthService(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    public String login(AuthRequest request) {

        if (!validUsername.equals(request.getUsername()) ||
            !validPassword.equals(request.getPassword())) {
            throw new JwtAuthenticationException("Credenciales inválidas");
        }

        return jwtService.generateToken(request.getUsername());
    }
}