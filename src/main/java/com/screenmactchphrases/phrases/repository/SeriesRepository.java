package com.screenmactchphrases.phrases.repository;

import com.screenmactchphrases.phrases.model.Serie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeriesRepository extends JpaRepository<Serie, Long> {
}

