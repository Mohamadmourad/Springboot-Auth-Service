package com.mourad511.auth_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mourad511.auth_service.dto.auth.LoginRequest;
import com.mourad511.auth_service.dto.auth.LoginResponse;
import com.mourad511.auth_service.dto.auth.SignupRequest;
import com.mourad511.auth_service.dto.auth.SignupResponse;
import com.mourad511.auth_service.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Tag(name = "Authentication Controller", description = "APIs for user authentication")
@RestController
@RequestMapping("/api/auth")
@Validated
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "User Signup", description = "Register a new user")
    @ApiResponse(responseCode = "201", description = "User created successfully")
    @PostMapping("signup")
    public ResponseEntity<SignupResponse> signup(@Valid @RequestBody SignupRequest request) {
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(authService.signup(request));
    }

    @Operation(summary = "User Login", description = "Authenticate an existing user")
    @ApiResponse(responseCode = "200", description = "User logged in successfully")
    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
    
}
