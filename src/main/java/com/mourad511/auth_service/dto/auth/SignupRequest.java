package com.mourad511.auth_service.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
    name = "SignupRequest",
    description = "Signup Request DTO"
)
public class SignupRequest {
    @Schema(description = "Username of the new user", example = "john_doe")
    @NotEmpty(message = "Username is required")
    @Size(min = 3, max = 30, message = "Username must be between 3 and 30 characters")
    private String username;

    @Schema(description = "Email of the new user", example = "test@email.com")
    @NotEmpty(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @Schema(description = "Password of the new user", example = "P@ssw0rd!")
    @NotEmpty(message = "Password is required")
    private String password;
}
