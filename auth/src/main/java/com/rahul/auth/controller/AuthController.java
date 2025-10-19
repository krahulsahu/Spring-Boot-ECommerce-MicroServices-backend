package com.rahul.auth.controller;

import com.rahul.auth.dto.RegisterRequest;
import com.rahul.auth.dto.LoginRequest;
import com.rahul.auth.dto.AuthResponse;
import com.rahul.auth.model.AuthUser;
import com.rahul.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthUser> register(@Valid @RequestBody RegisterRequest req) {
        AuthUser user = AuthUser.builder()
                .email(req.getEmail())
                .password(req.getPassword())
                .role(req.getRole())
                .build();

        AuthUser saved = service.register(user);
        // do not return password in response — null it
        saved.setPassword(null);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        String token = service.login(req.getEmail(), req.getPassword());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
