package com.read_fy.api.controllers;

import com.read_fy.api.dtos.LoginRequestDTO;
import com.read_fy.api.dtos.LoginResponseDTO;
import com.read_fy.api.dtos.RegisterRequestDTO;
import com.read_fy.api.dtos.RegisterResponseDTO;
import com.read_fy.api.models.User;
import com.read_fy.api.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid LoginRequestDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDTO> register(@RequestBody @Valid RegisterRequestDTO dto) {
        User user = authService.register(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/auth/register")
                .buildAndExpand(user.getId())
                .toUri();

        return ResponseEntity.created(uri).body(
                new RegisterResponseDTO(user.getFullName(), user.getEmail(), user.getReadings())
        );
    }
}
