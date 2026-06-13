package com.pbo2.Sunshine.service;

import org.springframework.stereotype.Service;

import com.pbo2.Sunshine.model.User;
import com.pbo2.Sunshine.repository.UserRepository;

@Service
public class AuthService {
    
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }
}
