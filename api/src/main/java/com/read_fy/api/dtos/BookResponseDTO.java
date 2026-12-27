package com.read_fy.api.dtos;

import com.read_fy.api.mapping.author.Author;
import com.read_fy.api.mapping.genre.Genre;

import java.util.List;

public record BookResponseDTO(
        String title,
        List<Author> authors,
        String description,
        List<Genre> genres,
        String coverId
) {}