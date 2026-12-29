package com.read_fy.api.services;

import com.read_fy.api.dtos.LoginRequestDTO;
import com.read_fy.api.dtos.LoginResponseDTO;
import com.read_fy.api.dtos.RegisterRequestDTO;
import com.read_fy.api.enums.UserRole;
import com.read_fy.api.exceptions.UserAlreadyExists;
import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public AuthService(AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {
        UsernamePasswordAuthenticationToken credentials = new UsernamePasswordAuthenticationToken(dto.email(), dto.password());

        authenticationManager.authenticate(credentials);

        return new LoginResponseDTO("PENDENTE");
    }

    public User register(RegisterRequestDTO dto) {
        if (userRepository.findByEmail(dto.email()).isPresent()) {
            throw new UserAlreadyExists();
        }

        String encryptedPassword = passwordEncoder.encode(dto.password());

        return userRepository.save(
                new User(dto.fullName(), dto.email(), encryptedPassword, UserRole.USER)
        );
    }
}
