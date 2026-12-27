package com.read_fy.api.controllers;

import com.read_fy.api.services.ReadingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/readings")
public class ReadingController {
    @Autowired
    private ReadingService readingService;

    @PostMapping
    public ResponseEntity<String> create(@RequestParam Long userId, @RequestParam String bookId) {
        readingService.create(userId, bookId);

        return ResponseEntity.ok("Começou a leitura!");
    }
}
