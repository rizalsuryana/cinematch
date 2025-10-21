package com.enigmacamp.lc.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

public class GeminiDto {

    //DTO utk di helper 'extractTitlesFromRecommendation'
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class FilmRecommendation {
        private String title;
        private String genre;
        private Integer year;
    }

    // Strutur Request ke Gemini API
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ApiRequest {
        private List<Content> contents;
    }

    // Strutur Response dari Gemini API
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ApiResponse {
        private List<Candidate> candidates;
    }

    // Inner Class untuk konten request/response
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Content {
        private List<Part> parts;
    }

    // Inner Class untuk bagian teks
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Part {
        private String text;
    }

    // Inner Class untuk kandidat respons
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Candidate {
        private Content content;
    }
}
