package com.read_fy.api.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "readings")
public class Reading {
    private Long userId;
    private String bookId;
    private Long lastPageRead;
    private String genre;
    private Long totalTimeRead;
}
