package com.screenmactchphrases.phrases.controller;

import com.screenmactchphrases.phrases.model.Serie;
import com.screenmactchphrases.phrases.services.SerieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SerieController {
    private final SerieService service;
    public SerieController(SerieService service) {
        this.service = service;
    }

    @GetMapping("/series/frases")
    public Serie buscarFrase() {
        return service.buscarFraseAleatoria();
    }
}
