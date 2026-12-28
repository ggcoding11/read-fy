package com.read_fy.api.services;

import com.read_fy.api.dtos.BookResponseDTO;
import com.read_fy.api.mapping.author.Author;
import com.read_fy.api.mapping.genre.Genre;
import com.read_fy.api.mapping.search.SearchResult;
import com.read_fy.api.mapping.works.Work;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
public class BookService {
    @Autowired
    private AuthorService authorService;

    @Autowired
    private GenreService genreService;

    RestClient restClient = RestClient.create();

    public SearchResult find(String title) {
        return restClient.get()
                .uri("https://openlibrary.org/search.json?title={title}", title)
                .accept(APPLICATION_JSON)
                .retrieve()
                .body(SearchResult.class);
    }

    public BookResponseDTO findById(String id) {
         Work work = restClient.get()
                .uri("https://openlibrary.org/works/{id}.json", id)
                .accept(APPLICATION_JSON)
                .retrieve()
                .body(Work.class);

         return new BookResponseDTO(
                 work.getTitle(),
                 getAllAuthors(work),
                 work.getDescription(),
                 getAllGenres(work),
                 work.getCovers().get(0)
         );
    }


    public List<Author> getAllAuthors(Work work) {
        return work.getAuthors().stream().map(workAuthor -> {
            String key = workAuthor.author().key();

            return authorService.findById(key.substring(9));
        }).collect(Collectors.toList());
    }

    public List<Genre> getAllGenres(Work work) {
        return work.getGenres().stream().map(workGenre -> {
            String key = workGenre.key();

            return genreService.findById(key.substring(6));
        }).collect(Collectors.toList());
    }
}
