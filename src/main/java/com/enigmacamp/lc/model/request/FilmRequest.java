package com.enigmacamp.lc.model.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FilmRequest {
    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Genre is Required")
    private String genre;

    @NotNull(message = "Year is required")
    //film pertama berdasarkan google 1895
    @Min(value = 1895,message = "Year must be a valid film year (e.g, 1895 or later)")
    private Integer year;

    private String description;
}
