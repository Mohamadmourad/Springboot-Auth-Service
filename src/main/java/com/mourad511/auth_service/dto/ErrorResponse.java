package com.mourad511.auth_service.dto;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(
    name = "ErrorResponse",
    description = "Error Response DTO"
)
@Data
@AllArgsConstructor
public class ErrorResponse {
    @Schema(description = "API path where the error occurred", example = "/api/auth/login")
    private String apiPath;
    @Schema(description = "HTTP status of the error", example = "401")
    private HttpStatus status;
    @Schema(description = "Error message", example = "Invalid credentials")
    private String message;
    @Schema(description = "Timestamp when the error occurred", example = "2024-06-15T14:30:00")
    private LocalDateTime errorTime;
}
