package com.enigmacamp.lc.controller;


import com.enigmacamp.lc.client.dto.GeminiDto;
import com.enigmacamp.lc.model.response.ApiResponse;
import com.enigmacamp.lc.service.GeminiService;
import com.enigmacamp.lc.utils.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class GeminiController {
    private final GeminiService geminiService;

    // ENDPOINT: POST /api/v1/users/{id}/recommendations
    @PostMapping("/{id}/recommendations")
    public ResponseEntity<ApiResponse<List<GeminiDto.FilmRecommendation>>> generateRecommendation(@PathVariable Long id) {

        List<GeminiDto.FilmRecommendation> recommendations =
                geminiService.generateAndSaveRecommendationFilm(id);

        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                "Film recommendations generated and saved successfully",
                recommendations
        );
    }
}
