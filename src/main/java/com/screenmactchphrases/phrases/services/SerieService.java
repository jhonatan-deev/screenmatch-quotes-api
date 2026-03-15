package com.screenmactchphrases.phrases.services;

import com.screenmactchphrases.phrases.model.Serie;
import com.screenmactchphrases.phrases.repository.SeriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
@Service
public class SerieService {
    @Autowired
    private final SeriesRepository repository;

    public SerieService(SeriesRepository repository) {
        this.repository = repository;
    }
    public Serie buscarFraseAleatoria() {

        List<Serie> series = repository.findAll();

        Random random = new Random();
        int index = random.nextInt(series.size());

        return series.get(index);
    }
}
