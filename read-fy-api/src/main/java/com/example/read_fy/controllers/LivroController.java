package com.example.read_fy.controllers;

import com.example.read_fy.models.Livro;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static tools.jackson.databind.type.LogicalType.Map;

@RestController
@RequestMapping("/livros")
public class LivroController {
    private final RestClient restClient;

    public LivroController(RestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping
    public List<Livro> buscar(@RequestParam String q) {
        try {
            return restClient
                    .get()
                    .uri("/search.json?q={q}", q)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<Livro>>() {
                    });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable String id) {
        return restClient.get()
                .uri("/works/{id}.json", id)
                .retrieve()
                .onStatus(status -> status.value() == 404, (req, res) -> {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado: " + id);
                })
                .body(Livro.class);
    }
}
