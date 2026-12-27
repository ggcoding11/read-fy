package com.read_fy.api.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "readings")
public class Reading {
    public Reading(String bookId, Integer lastPageRead, Integer totalTimeRead, User user) {
        this.bookId = bookId;
        this.lastPageRead = lastPageRead;
        this.totalTimeRead = totalTimeRead;
        this.user = user;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookId;
    private Integer lastPageRead;
    private Integer totalTimeRead;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;
}
