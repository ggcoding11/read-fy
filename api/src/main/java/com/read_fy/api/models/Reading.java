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
    public Reading(String bookId, Integer lastPageRead, Double totalMinutesRead, User user) {
        this.bookId = bookId;
        this.lastPageRead = lastPageRead;
        this.totalMinutesRead = totalMinutesRead;
        this.user = user;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookId;
    private Integer lastPageRead;
    private Double totalMinutesRead;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;
}
