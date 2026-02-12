package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.service.UserDataService;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserDataController {

    private final UserDataService service;

    @Autowired
    public UserDataController(UserDataService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO dto) {
        return service.login(dto.getUsername(), dto.getPassword());
    }
}
