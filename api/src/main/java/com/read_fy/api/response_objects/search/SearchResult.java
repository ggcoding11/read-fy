package com.read_fy.api.response_objects.search;

import lombok.Getter;

import java.util.List;

@Getter
public class SearchResult {
    private String numFound;
    private List<Docs> docs;
}
