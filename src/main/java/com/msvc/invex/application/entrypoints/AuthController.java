package com.msvc.invex.application.entrypoints;

import lombok.Data;
import org.springframework.web.bind.annotation.*;

import com.msvc.invex.application.service.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/token")
    public TokenResponse generate(@RequestBody AuthRequest request) {
        String token = jwtService.generateToken(request.getUsername());
        return new TokenResponse(token);
    }

    @PostMapping("/validate")
    public boolean validate(@RequestBody TokenRequest request) {
        return jwtService.validateToken(request.getToken());
    }
}

@Data
class AuthRequest {
    private String username;
}

@Data
class TokenRequest {
    private String token;
}

@Data
class TokenResponse {
    private final String token;
}