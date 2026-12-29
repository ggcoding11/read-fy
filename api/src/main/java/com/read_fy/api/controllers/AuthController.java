package com.read_fy.api.controllers;

import com.read_fy.api.dtos.LoginRequestDTO;
import com.read_fy.api.dtos.RegisterRequestDTO;
import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody @Valid LoginRequestDTO dto) {
        UsernamePasswordAuthenticationToken credentials = new UsernamePasswordAuthenticationToken(dto.email(), dto.password());

        authenticationManager.authenticate(credentials);

        return ResponseEntity.ok("Login feito com sucesso!");
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegisterRequestDTO dto) {
        if (userRepository.findByEmail(dto.email()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        String encryptedPassword = passwordEncoder.encode(dto.password());

        User user = new User(dto.fullName(), dto.email(), encryptedPassword);

        userRepository.save(user);

        return ResponseEntity.ok("Usuário criado com sucesso!");
    }
}
