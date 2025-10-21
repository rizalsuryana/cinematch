package com.enigmacamp.lc.service;

import com.enigmacamp.lc.entity.Film;
import com.enigmacamp.lc.exception.ResourceNotFoundException;
import com.enigmacamp.lc.model.request.FilmRequest;
import com.enigmacamp.lc.repository.FilmRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FilmService {

    private final FilmRepository filmRepository;

    @Transactional(rollbackFor = Exception.class)
    public Film create(FilmRequest request) {
        Film film = Film.builder()
                .title(request.getTitle())
                .genre(request.getGenre())
                .year(request.getYear())
                .description(request.getDescription())
                .build();

        return filmRepository.save(film);
    }

    public Page<Film> getAll(Pageable pageable) {
        return filmRepository.findAll(pageable);
    }

    public Film getById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Film with id" + id + "is not found"));
    }

    @Transactional(rollbackFor = Exception.class)
    public Film updat(Long id, FilmRequest request) {

        // get id
        Film updateFilm = getById(id);

        //Mapping
        updateFilm.setTitle(request.getTitle());
        updateFilm.setGenre(request.getGenre());
        updateFilm.setYear(request.getYear());
        updateFilm.setDescription(request.getDescription());

        return filmRepository.save(updateFilm);
    }

    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id){
        Film deleteFilm = getById(id);
        filmRepository.delete(deleteFilm);
    }

}
