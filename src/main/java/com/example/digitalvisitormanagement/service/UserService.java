package com.example.digitalvisitormanagement.service;

import java.util.List;

import com.example.digitalvisitormanagement.dto.AuthRequest;
import com.example.digitalvisitormanagement.dto.AuthResponse;
import com.example.digitalvisitormanagement.model.User;

public interface UserService {
    User registerUser(AuthRequest request);
    AuthResponse login(AuthRequest request);
    User createUser(User user);
    User getUser(Long id);
    User getByUsername(String username);
    List<User> getAllUsers();
}
