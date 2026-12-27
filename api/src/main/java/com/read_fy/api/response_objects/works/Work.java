package com.read_fy.api.response_objects.works;

import lombok.Getter;

import java.util.List;

@Getter
public class Work {
    private String title;
    private List<Author> authors;
    private String description;
    private List<Genre> genres;
}
