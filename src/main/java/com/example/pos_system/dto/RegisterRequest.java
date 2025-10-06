package com.example.pos_system.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class RegisterRequest {
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50)
    private String username;
    
    @NotBlank(message = "Password is required")
    @Size(min = 6)
    private String password;
    
    @NotBlank(message = "Email is required")
    @Email
    private String email;
}