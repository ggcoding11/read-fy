package com.read_fy.api.controllers;

import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import com.read_fy.api.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;

@RestController
@RequestMapping("/books")
public class LivroController {
    @Autowired
    private RestClient.Builder restClientBuilder;

    @Autowired
    private LivroService livroService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/{userId}/{livroId}")
    public ResponseEntity iniciarLeitura(@PathVariable Long userId, @PathVariable String livroId) {
        User user = new User("Gustavo", "123456", new ArrayList<>());

        user = userRepository.save(user);

        livroService.iniciarLeitura(user.getId(), livroId);

        return ResponseEntity.ok("Começou a leitura!");
    }
}
