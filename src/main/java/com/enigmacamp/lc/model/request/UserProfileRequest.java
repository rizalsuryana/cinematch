package com.enigmacamp.lc.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileRequest {
    private Long id;
    @NotBlank(message = "username is required")
    private String username;

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Birthdate is required")
    private LocalDate birthDate;

    private String personality;

    @NotEmpty(message = "Hobbies list is required")
    private List<String> hobbies;
}
