package com.screenmactchphrases.phrases.controller;

import com.screenmactchphrases.phrases.model.Serie;
import com.screenmactchphrases.phrases.services.SerieService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/series")
public class SerieController {
    private final SerieService service;
    public SerieController(SerieService service) {
        this.service = service;
    }

    @GetMapping("/frases")
    public Serie buscarFrase() {
        return service.buscarFraseAleatoria();
    }

    @GetMapping("/buscar-serie")
    public Serie buscarSerie(@RequestParam String nome) {
        return service.buscarECadastrarSerieOmdb(nome);
    }
}
