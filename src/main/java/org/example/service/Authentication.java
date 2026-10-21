package org.example.service;

import org.example.Entities.User;

import java.util.ArrayList;
import java.util.List;

public class Authentication {
    private List<User> registeredUsers = new ArrayList<>();

    public void registerUser(User user) {
        registeredUsers.add(user);
    }

    public boolean login(String email, String password) {
        if (email == null || password == null) {
            return false;
        }

        for (User user : registeredUsers) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }




}
