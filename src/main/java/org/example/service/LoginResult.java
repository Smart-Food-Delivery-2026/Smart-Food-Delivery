package org.example.service;

public class LoginResult {
    private final boolean success;
    private final String message;
    private final String role;

    private LoginResult(boolean success, String message, String role) {
        this.success = success;
        this.message = message;
        this.role = role;
    }

    public static LoginResult success(String role) {
        return new LoginResult(true, "Login successful", role);
    }

    public static LoginResult failure(String message) {
        return new LoginResult(false, message, null);
    }

    public boolean isSuccess() { return success; }

    public String getMessage() { return message; }

    public String getRole() { return role; }
}