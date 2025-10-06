package com.example.pos_system.exception;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
public class ErrorResponse {
    private LocalDateTime timestamp;
    private String message;
    private int status;
}