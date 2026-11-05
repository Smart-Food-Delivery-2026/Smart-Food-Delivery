package org.example.service;

import org.example.Entities.User;

import java.util.ArrayList;
import java.util.List;

public class Authentication {
    private List<User> registeredUsers = new ArrayList<>();
    private static final String INVALID_CREDENTIALS = "Invalid email or password.";
    private static final String MISSING_INPUT = "Email and password are required.";


    public void registerUser(User user) {
        registeredUsers.add(user);
    }

    public boolean login(String email, String password) {
        return authenticate(email, password).isSuccess();
        }
        public LoginResult authenticate(String email, String password) {
            if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
                return LoginResult.failure(MISSING_INPUT);
            }

        for (User user : registeredUsers) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return LoginResult.success(user.getRole());
            }
        }
        return LoginResult.failure(INVALID_CREDENTIALS);
    }

}
