package com.read_fy.api.services;

import com.read_fy.api.dtos.UpdateRequestDTO;
import com.read_fy.api.exceptions.ResourceNotFound;
import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Usuário com esse id não foi encontrado!"));
    }

    public void deleteById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Usuário com esse id não foi encontrado!"));

        userRepository.deleteById(id);
    }

    public User update(Long id, UpdateRequestDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Usuário com esse id não foi encontrado!"));

        if (dto.email() != null) {
            user.setEmail(dto.email());
        }

        if (dto.fullName() != null) {
            user.setEmail(dto.email());
        }

        if (dto.password() != null) {
            user.setPassword(dto.password());
        }

        if (dto.readings() != null) {
            user.setReadings(dto.readings());
        }

        return userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário com esse email não foi encontrado!"));
    }
}
