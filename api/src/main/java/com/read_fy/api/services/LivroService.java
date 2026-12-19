package com.read_fy.api.services;

import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    @Autowired
    UserRepository userRepository;

    public void iniciarLeitura(Long userId, String livroId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        List<String> listaLivros = user.getLivros();

        listaLivros.add(livroId);

        user.setLivros(listaLivros);
    }
}
