package com.enigmacamp.lc.model.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class FilmResponse {
    private Long id;
    private String title;
    private String genre;
    private Integer year;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
