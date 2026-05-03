package com.msvc.invex.application.entrypoints.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msvc.invex.application.entrypoints.dto.AuthRequest;
import com.msvc.invex.application.entrypoints.dto.TokenResponse;
import com.msvc.invex.application.service.AuthService;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/token")
    public TokenResponse login(@RequestBody AuthRequest request) {
        String token = service.login(request);
        return new TokenResponse(token);
    }
}