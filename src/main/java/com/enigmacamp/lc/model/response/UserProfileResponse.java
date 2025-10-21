package com.enigmacamp.lc.model.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class UserProfileResponse {
    private Long id;
    private String username;

    private String name;
    private LocalDate birthDate;
    private String personality;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<String> hobbies;
    private List<String> recommendedFilms;
}
