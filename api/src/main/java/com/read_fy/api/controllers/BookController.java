package com.read_fy.api.controllers;

import com.read_fy.api.dtos.BookResponseDTO;
import com.read_fy.api.mapping.search.SearchResult;
import com.read_fy.api.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<SearchResult> find(@RequestParam String title) {
        return ResponseEntity.ok(bookService.find(title));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDTO> findById(@PathVariable String id) {
        return ResponseEntity.ok(bookService.findById(id));
    }
}
