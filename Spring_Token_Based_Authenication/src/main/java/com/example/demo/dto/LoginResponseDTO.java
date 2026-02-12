package com.example.demo.dto;

public class LoginResponseDTO {
    private boolean success; // Added this
    private String message;
    private String role;

    public LoginResponseDTO(boolean success, String message, String role) {
        this.success = success;
        this.message = message;
        this.role = role;
    }

    // Getters
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public String getRole() { return role; }
}