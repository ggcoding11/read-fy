package com.read_fy.api.controllers;

import com.read_fy.api.response_objects.works.Work;
import com.read_fy.api.response_objects.search.SearchResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@RestController
@RequestMapping("/books")
public class BookController {
    RestClient restClient = RestClient.create();

    @GetMapping
    public ResponseEntity<SearchResult> find(@RequestParam String title) {
        SearchResult searchResult = restClient.get()
                .uri("https://openlibrary.org/search.json?title={title}", title)
                .accept(APPLICATION_JSON)
                .retrieve()
                .body(SearchResult.class);
        return ResponseEntity.ok(searchResult);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Work> findById(@PathVariable String id) {
        Work work = restClient.get()
                .uri("https://openlibrary.org/works/{id}.json", id)
                .accept(APPLICATION_JSON)
                .retrieve()
                .body(Work.class);

        return ResponseEntity.ok(work);
    }
}
