package com.mourad511.auth_service.dto.auth;

public record LoginResponse(
    String message,
    String authToken
) {
    
}
