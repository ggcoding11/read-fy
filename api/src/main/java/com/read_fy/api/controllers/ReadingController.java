package com.read_fy.api.controllers;

import com.read_fy.api.services.ReadingService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/readings")
public class ReadingController {
    private final ReadingService readingService;

    public ReadingController(ReadingService readingService) {
        this.readingService = readingService;
    }

    @PostMapping
    public ResponseEntity<String> create(
            @RequestParam @Positive(message = "O id do usuário deve ser maior que 0!") Long userId,
            @RequestParam @NotBlank (message = "O id do livro não pode ser vazio!") String bookId
    ) {
        readingService.create(userId, bookId);

        return ResponseEntity.ok("Começou a leitura!");
    }
}
