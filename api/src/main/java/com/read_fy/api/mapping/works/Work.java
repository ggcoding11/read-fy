package com.read_fy.api.mapping.works;

import java.util.List;

public record Work(
        String title,
        List<WorkAuthor> authors,
        String description,
        List<WorkGenre> genres,
        List<String> covers
){}
