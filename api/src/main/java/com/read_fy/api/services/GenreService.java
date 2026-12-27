package com.read_fy.api.services;

import com.read_fy.api.mapping.genre.Genre;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
public class GenreService {
    RestClient restClient = RestClient.create();

    public com.read_fy.api.mapping.genre.Genre findById(String id) {
        return restClient.get()
                .uri("https://openlibrary.org/tags/{id}.json", id)
                .accept(APPLICATION_JSON)
                .retrieve()
                .body(Genre.class);
    }

}
