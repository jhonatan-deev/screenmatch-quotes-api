package com.screenmactchphrases.phrases.model;

import jakarta.persistence.*;

@Entity
@Table(name = "series")
public class Serie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String personagem;
    private String frase;
    private String poster;

    public Serie() {}
    public Serie(String titulo, String personagem, String frase, String poster) {
        this.titulo = titulo;
        this.personagem = personagem;
        this.frase = frase;
        this.poster = poster;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPersonagem() {
        return personagem;
    }

    public String getFrase() {
        return frase;
    }

    public String getPoster() {
        return poster;
    }
}
