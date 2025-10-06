package com.example.moviemanagement.controller;

import com.example.moviemanagement.dto.MovieDto;
import com.example.moviemanagement.dto.MovieResponseDto;
import com.example.moviemanagement.service.MovieServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
@Tag(name = "Movie Management", description = "APIs for managing movies")
public class MovieController {

    @Autowired
    private MovieServiceImpl movieService;

    @PostMapping
    @Operation(summary = "Add a new movie")
    public ResponseEntity<MovieResponseDto> addMovie(@RequestBody MovieDto movieDto) {
        MovieResponseDto responseDto = movieService.addMovie(movieDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);

    }

    @GetMapping
    @Operation(summary = "Get all movies")
    public ResponseEntity<List<MovieResponseDto>> getAllMovies() {
        List<MovieResponseDto> movies = movieService.getAllMovies();
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get movie by ID")
    public ResponseEntity<MovieResponseDto> getMovieById(@PathVariable Long id) {
        MovieResponseDto movie = movieService.getMovieById(id);
        return ResponseEntity.ok(movie);
    }

    @GetMapping("/title/{title}")
    @Operation(summary = "Get movie by exact title")
    public ResponseEntity<MovieResponseDto> getMovieByTitle(@PathVariable String title) {
        MovieResponseDto movie = movieService.getMovieByTitle(title);
        return ResponseEntity.ok(movie);
    }

    @GetMapping("/search")
    @Operation(summary = "Search movies by title containing")
    public ResponseEntity<List<MovieResponseDto>> searchMoviesByTitle(@RequestParam String title) {
        List<MovieResponseDto> movies = movieService.searchMoviesByTitle(title);
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/watched")
    @Operation(summary = "Get movies watched")
    public ResponseEntity<List<MovieResponseDto>> getWatchedMovies() {
        List<MovieResponseDto> movies = movieService.getWatchedMovies();
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/to-watch")
    public ResponseEntity<List<MovieResponseDto>> getMoviesToWatch() {
        List<MovieResponseDto> movies = movieService.getMoviesToWatch();
        return ResponseEntity.ok(movies);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponseDto> updateMovie(@PathVariable Long id, @RequestBody MovieDto movieDto) {
//        List<MovieResponseDto> movies = movieService.getMoviesToWatch();
        MovieResponseDto movie = movieService.updateMovie(id, movieDto);
        return ResponseEntity.ok(movie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMovieById(@PathVariable Long id) {
        movieService.deleteMovieById(id);
        return ResponseEntity.ok("");
    }

    @GetMapping("/genre/{genre}")
    @Operation(summary = "Get movies by genre")
    public ResponseEntity<List<MovieResponseDto>> getMovieByGenre(@PathVariable String genre) {
        List<MovieResponseDto> movies = movieService.getMovieByGenre(genre);
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/year/{year}")
    @Operation(summary = "Get movies by release year")
    public ResponseEntity<List<MovieResponseDto>> getMovieByYear(@PathVariable Integer year) {
        List<MovieResponseDto> movies = movieService.getMovieByYear(year);
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/genres")
    @Operation(summary = "Get all available genres")
    public ResponseEntity<List<String>> getAllGenres() {
        List<String> genres = movieService.getAllGenres();
        return ResponseEntity.ok(genres);
    }

    @GetMapping("/language/{language}")
    @Operation(summary = "Get movies list by language")
    public ResponseEntity<List<MovieResponseDto>>getMoviesByLanguage(@PathVariable String language){
       List<MovieResponseDto> list = movieService.getMoviesByLanguage(language);
       return ResponseEntity.ok(list);
    }

    @Operation(summary = "Mark a movie as watched")
    @PatchMapping("/{id}/watched")
    public ResponseEntity<MovieResponseDto> markAsWatched(@PathVariable Long id) {
        MovieResponseDto movie = movieService.markAsWatched(id);
        return ResponseEntity.ok(movie);
    }

    @PostMapping("/upload")
    @Operation(summary = "Upload movies from CSV file")
    public ResponseEntity<List<MovieResponseDto>> uploadMovies(@RequestParam MultipartFile uploadMovies) {
        List<MovieResponseDto> movies = movieService.uploadMovies(uploadMovies);
        return new ResponseEntity<>(movies, HttpStatus.CREATED);
    }


}
