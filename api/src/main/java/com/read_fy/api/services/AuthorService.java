package com.read_fy.api.services;

import com.read_fy.api.mapping.author.Author;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestClient;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
public class AuthorService {
    RestClient restClient = RestClient.create();

    public Author findById(@PathVariable String id) {
        Author author = restClient.get()
                .uri("https://openlibrary.org/authors/{id}.json", id)
                .accept(APPLICATION_JSON)
                .retrieve()
                .body(Author.class);

        return author;
    }
}
