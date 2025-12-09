package com.mourad511.auth_service.dto.auth;

public record SignupResponse(
    String message,
    String authToken
) {
    
}
