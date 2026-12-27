package com.read_fy.api.response_objects.search;

import lombok.Getter;

import java.util.List;

@Getter
public class Docs {
    private String key;
    private String title;
    private List<String> author_name;
}
