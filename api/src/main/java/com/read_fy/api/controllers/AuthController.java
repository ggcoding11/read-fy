package com.read_fy.api.controllers;

import com.read_fy.api.dtos.LoginRequestDTO;
import com.read_fy.api.dtos.LoginResponseDTO;
import com.read_fy.api.dtos.RegisterRequestDTO;
import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import com.read_fy.api.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid LoginRequestDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegisterRequestDTO dto) {
        return ResponseEntity.ok(authService.register(dto));
    }
}
