package com.screenmactchphrases.phrases.services;

import com.screenmactchphrases.phrases.config.OmdbConfig;
import com.screenmactchphrases.phrases.dto.DadosSerie;
import com.screenmactchphrases.phrases.model.Serie;
import com.screenmactchphrases.phrases.repository.SeriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

@Service
public class SerieService {
    Scanner dadosDigitados = new Scanner(System.in);
    @Autowired
    private final SeriesRepository repository;
    private List<Serie> series = new ArrayList<>();

    private final OmdbConfig omdbConfig;
    private ConsumoApi consumoApi;
    private ConverterDados converterDados;

    public SerieService(SeriesRepository repository, OmdbConfig omdbConfig, ConsumoApi consumoApi, ConverterDados converterDados) {
        this.repository = repository;
        this.omdbConfig = omdbConfig;
        this.consumoApi = consumoApi;
        this.converterDados = converterDados;
    }
    public Serie buscarFraseAleatoria() {

        List<Serie> series = repository.findAll();

        if (series.isEmpty()) {
            return null;
        }

        Random random = new Random();
        int index = random.nextInt(series.size());

        return series.get(index);
    }

    public Serie buscarECadastrarSerieOmdb(String nomeSerie) {

        System.out.println("Buscando série na OMDb: " + nomeSerie);

        String url = omdbConfig.getUrl() + nomeSerie.replace(" ", "+") + "&apikey=" + omdbConfig.getApiKey();

        String json = consumoApi.obterDados(url);

        System.out.println("JSON recebido:");
        System.out.println(json);

        DadosSerie dados = converterDados.obterDados(json, DadosSerie.class);
        System.out.println("Digite o nome de um personagem da Serie: :");
        String personagem= dadosDigitados.nextLine();
        System.out.println("Digite o nome de um frase: :");
        String frase = dadosDigitados.nextLine();
        Serie serie = new Serie(
                dados.titulo(),
                dados.poster(),
                personagem,
                frase
        );
        repository.save(serie);
        return serie;
    }
}
