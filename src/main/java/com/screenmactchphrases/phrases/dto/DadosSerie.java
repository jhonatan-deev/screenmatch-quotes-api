package com.screenmactchphrases.phrases.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(

        @JsonAlias("Title")
        String titulo,

        String personagem,

        String frase,

        @JsonAlias("Poster")
        String poster

) {}