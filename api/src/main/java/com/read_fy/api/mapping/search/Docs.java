package com.read_fy.api.mapping.search;

import java.util.List;

public record Docs(
        String key,
        String title,
        List<String> author_name,
        Integer first_publish_year,
        String cover_i
) {}
