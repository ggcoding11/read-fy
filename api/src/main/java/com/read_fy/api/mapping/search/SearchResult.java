package com.read_fy.api.mapping.search;

import java.util.List;

public record SearchResult(
        String numFound,
        List<Docs> docs
) {}
