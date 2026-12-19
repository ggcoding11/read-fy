package com.read_fy.api.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.awt.print.Book;
import java.util.List;

@Entity
@NoArgsConstructor
@Table(name = "users")
public class User {
    public User(String usuario, String senha, List<String> livros) {
        this.usuario = usuario;
        this.senha = senha;
        this.livros = livros;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String usuario;
    private String senha;
    private List<String> livros;

    public Long getId() {
        return id;
    }

    public List<String> getLivros() {
        return livros;
    }

    public void setLivros(List<String> livros) {
        this.livros = livros;
    }
}
