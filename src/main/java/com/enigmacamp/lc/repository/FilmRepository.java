package com.enigmacamp.lc.repository;

import com.enigmacamp.lc.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmRepository extends JpaRepository<Film, Long> {
}
