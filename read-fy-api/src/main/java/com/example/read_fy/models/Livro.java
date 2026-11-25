package com.example.read_fy.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Livro {
    private String title;
    private String description;
    private List<Author> authors;
}
