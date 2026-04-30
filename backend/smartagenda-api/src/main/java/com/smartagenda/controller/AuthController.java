package com.smartagenda.controller;

import com.smartagenda.dto.*;
import com.smartagenda.service.AuthService;
import com.smartagenda.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request); // doit retourner access + refresh
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshRequest request) {

        String refreshToken = request.getRefreshToken();

        // 1. validation
        if (!jwtService.isValid(refreshToken)) {
            return ResponseEntity.status(401).build();
        }

        // 2. extraction user
        String email = jwtService.extractEmail(refreshToken);

        // 3. nouveau access token
        String newAccessToken = jwtService.generateToken(email);

        // 4. réponse propre
        return ResponseEntity.ok(
                new AuthResponse(newAccessToken, refreshToken)
        );
    }
}