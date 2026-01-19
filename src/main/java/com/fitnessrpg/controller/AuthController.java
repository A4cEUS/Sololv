package com.fitnessrpg.controller;

import com.fitnessrpg.dto.request;
import com.fitnessrpg.dto.response;
import com.fitnessrpg.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<response.ApiResponse<response.AuthResponse>> register(
            @Valid @RequestBody request.RegisterRequest registerRequest) {
        response.AuthResponse authResponse = authService.register(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response.ApiResponse.success(authResponse));
    }

    @PostMapping("/login")
    public ResponseEntity<response.ApiResponse<response.AuthResponse>> login(
            @Valid @RequestBody request.LoginRequest loginRequest) {
        response.AuthResponse authResponse = authService.login(loginRequest);
        return ResponseEntity.ok(response.ApiResponse.success(authResponse));
    }
}
