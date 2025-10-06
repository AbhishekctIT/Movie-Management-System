package com.example.moviemanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor
public class MovieResponseDto {
    private Long id;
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

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate watchDate;

    private String posterUrl;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}
