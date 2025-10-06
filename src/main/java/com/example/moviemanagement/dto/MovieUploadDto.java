package com.example.moviemanagement.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieUploadDto {
    private String title;
    private String director;
    private String genre;
    private Integer releaseYear;
    private String description;
    private Double rating;
    private Integer durationMinutes;
    private String language;
    private String country;
    private boolean isWatched;
    private LocalDate watchDate;
    private String posterUrl;
}
