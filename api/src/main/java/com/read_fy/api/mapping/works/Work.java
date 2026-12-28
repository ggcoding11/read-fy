package com.read_fy.api.mapping.works;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Work {
    private String title;
    private List<WorkAuthor> authors;
    private String description;
    private List<WorkGenre> genres;
    private List<String> covers;
}
