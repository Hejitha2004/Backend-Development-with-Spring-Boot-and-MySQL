package com.example.pos_system.dto;

import lombok.*;

@Data
@Builder
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private String username;
    private String email;
}