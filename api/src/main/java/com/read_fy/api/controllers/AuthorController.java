package com.read_fy.api.controllers;

import com.read_fy.api.response_objects.author.Author;
import com.read_fy.api.response_objects.search.SearchResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    RestClient restClient = RestClient.create();

    @GetMapping("/{id}")
    public ResponseEntity<Author> findById(@PathVariable String id) {
        Author author = restClient.get()
                .uri("https://openlibrary.org/authors/{id}.json", id)
                .accept(APPLICATION_JSON)
                .retrieve()
                .body(Author.class);

        return ResponseEntity.ok(author);
    }
}
