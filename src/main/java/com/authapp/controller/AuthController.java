package com.authapp.controller;

import com.authapp.dto.LoginRequest;
import com.authapp.service.LoginResilienceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final LoginResilienceService loginResilienceService;

    public AuthController(LoginResilienceService loginResilienceService) {
        this.loginResilienceService = loginResilienceService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        String token = loginResilienceService.login(loginRequest.getUsername(), loginRequest.getPassword());
        return ResponseEntity.ok(token);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        return ResponseEntity.ok("Logout successful");
    }

    @GetMapping("/auth")
    public ResponseEntity<String> authenticated() {
        return ResponseEntity.ok("Authenticated successfully");
    }
}