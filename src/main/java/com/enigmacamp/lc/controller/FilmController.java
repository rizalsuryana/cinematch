package com.enigmacamp.lc.controller;

import com.enigmacamp.lc.entity.Film;
import com.enigmacamp.lc.model.request.FilmRequest;
import com.enigmacamp.lc.model.response.ApiResponse;
import com.enigmacamp.lc.model.response.FilmResponse;
import com.enigmacamp.lc.service.FilmService;
import com.enigmacamp.lc.utils.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/films")
@RequiredArgsConstructor
public class FilmController {
    private final FilmService filmService;

    // Helper: Mapping Entity ke Response DTO
    private FilmResponse mapToResponse(Film film) {
        return FilmResponse.builder()
                .id(film.getId())
                .title(film.getTitle())
                .genre(film.getGenre())
                .year(film.getYear())
                .createdAt(film.getCreatedAt())
                .updatedAt(film.getUpdatedAt())
                .build();
    }

    // --- CRUD Endpoints ---

    @PostMapping
    public ResponseEntity<ApiResponse<FilmResponse>> createFilm(@RequestBody @Valid FilmRequest request) {
        Film newFilm = filmService.create(request);
        return ResponseUtil.buildSingleResponse(
                HttpStatus.CREATED,
                "Film created successfully",
                mapToResponse(newFilm)
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<FilmResponse>>> getAllFilms(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(Math.max(page - 1, 0), size);
        Page<Film> filmPage = filmService.getAll(pageable);

        Page<FilmResponse> responsePage = filmPage.map(this::mapToResponse);

        return ResponseUtil.buildPageResponse(
                HttpStatus.OK,
                "Film list retrieved successfully",
                responsePage
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FilmResponse>> getFilmById(@PathVariable Long id) {
        Film film = filmService.getById(id);
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                "Film retrieved successfully",
                mapToResponse(film)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<FilmResponse>> updateFilm(@PathVariable Long id, @RequestBody @Valid FilmRequest request) {
        Film updatedFilm = filmService.updat(id, request);
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                "Film updated successfully",
                mapToResponse(updatedFilm)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFilm(@PathVariable Long id) {
        filmService.delete(id);
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                "Film deleted successfully",
                null
        );
    }

}
