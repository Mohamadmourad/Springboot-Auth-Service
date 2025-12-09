package com.mourad511.auth_service.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
@Schema(
    name = "LoginRequest",
    description = "Login Request DTO"
)
public class LoginRequest {
    
    @Schema(description = "Username or Email of the user", example = "john_doe or john@example.com")
    @NotEmpty(message = "Username or Email is required")
    private String usernameOrEmail;

    @Schema(description = "Password of the user", example = "P@ssw0rd!")
    @NotEmpty(message = "Password is required")
    private String password;
}
