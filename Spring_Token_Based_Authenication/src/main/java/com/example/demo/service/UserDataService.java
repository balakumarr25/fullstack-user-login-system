package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.enitity.userdata;
import com.example.demo.repository.UserDataRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UserDataService {

    private final UserDataRepository userDataRepository;

    @Autowired
    public UserDataService(UserDataRepository userDataRepository) {
        this.userDataRepository = userDataRepository;
    }

    public LoginResponseDTO login(String username, String password) {
        userdata user = userDataRepository.findByUsername(username);
        
        if (user == null) {
            return new LoginResponseDTO(false, "Invalid username", null);
        }
        
        // Note: In production, use password hashing (BCrypt)
        if (!user.getPassword().equals(password)) {
            return new LoginResponseDTO(false, "Invalid password", null);
        }

        return new LoginResponseDTO(true, "Login Successful", user.getUserEnum().name());
    }
}