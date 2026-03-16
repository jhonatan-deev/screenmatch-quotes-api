package com.screenmactchphrases.phrases.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "series")
public class Serie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String poster;
    private String personagem;
    private String frase;

    @OneToMany(mappedBy = "serie")
    private List<Frases> frases;

    public Serie() {}
    public Serie(String titulo, String poster,  String personagem, String frase) {
        this.titulo = titulo;
        this.poster = poster;
        this.personagem = personagem;
        this.frase = frase;

    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPoster() {
        return poster;
    }

    public String getPersonagem() {
        return personagem;
    }

    public String getFrase() {
        return frase;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public void setPoster(String poster) {
        this.poster = poster;
    }

    public void setFrase(String frase) {
        this.frase = frase;
    }

    public void setPersonagem(String personagem) {
        this.personagem = personagem;
    }
}

