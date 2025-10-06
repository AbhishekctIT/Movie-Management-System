package com.example.moviemanagement.service;

import com.example.moviemanagement.dto.MovieDto;
import com.example.moviemanagement.dto.MovieResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MovieService {
    MovieResponseDto addMovie(MovieDto movieDto);

    List<MovieResponseDto> getAllMovies();

    MovieResponseDto getMovieById(Long id);

    MovieResponseDto getMovieByTitle(String title);

    List<MovieResponseDto> searchMoviesByTitle(String title);

    List<MovieResponseDto> getWatchedMovies();

    List<MovieResponseDto> getMoviesToWatch();

    MovieResponseDto updateMovie(Long id, MovieDto movieDto);

    void deleteMovieById(Long id);

    List<MovieResponseDto> getMovieByGenre(String genre);

    List<MovieResponseDto> getMovieByYear(Integer year);

    List<String> getAllGenres();

    MovieResponseDto markAsWatched(Long id);

    List<MovieResponseDto> uploadMovies(MultipartFile uploadMovies);

    List<MovieResponseDto> getMoviesByLanguage(String language);
}
