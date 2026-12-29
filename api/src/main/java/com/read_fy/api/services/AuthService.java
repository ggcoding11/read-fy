package com.read_fy.api.services;

import com.read_fy.api.dtos.LoginRequestDTO;
import com.read_fy.api.dtos.LoginResponseDTO;
import com.read_fy.api.dtos.RegisterRequestDTO;
import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;


    public LoginResponseDTO login(LoginRequestDTO dto) {
        UsernamePasswordAuthenticationToken credentials = new UsernamePasswordAuthenticationToken(dto.email(), dto.password());

        authenticationManager.authenticate(credentials);

        return new LoginResponseDTO("PENDENTE");
    }

    public String register(RegisterRequestDTO dto) {
        if (userRepository.findByEmail(dto.email()) != null) {
            return null;
        }

        String encryptedPassword = passwordEncoder.encode(dto.password());

        User user = new User(dto.fullName(), dto.email(), encryptedPassword);

        userRepository.save(user);

        return "Usuário criado com sucesso!";
    }
}
