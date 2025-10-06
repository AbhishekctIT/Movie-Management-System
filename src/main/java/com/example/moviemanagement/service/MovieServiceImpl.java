package com.example.moviemanagement.service;

import com.example.moviemanagement.dto.MovieDto;
import com.example.moviemanagement.dto.MovieResponseDto;
import com.example.moviemanagement.exception.MovieNotFoundException;
import com.example.moviemanagement.exception.ResourceAlreadyExistsException;
import com.example.moviemanagement.model.Movie;
import com.example.moviemanagement.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository movieRepository;
    private final ModelMapper modelMapper; //

    @Override
    public MovieResponseDto addMovie(MovieDto movieDto) {
        movieRepository.findByTitleAndIsDeletedFalse(movieDto.getTitle())
                .ifPresent(m -> {
                    throw new ResourceAlreadyExistsException("Movie with title '" + m.getTitle() + "' already exists");
                });
        Movie movie = modelMapper.map(movieDto, Movie.class);
        Movie savedMovie = movieRepository.save(movie);
        return modelMapper.map(savedMovie, MovieResponseDto.class);


    }

    @Override
    public List<MovieResponseDto> getAllMovies() {
        return movieRepository.findAllByIsDeletedFalse()
                .stream()
                .map(movie -> modelMapper.map(movie, MovieResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public MovieResponseDto getMovieById(Long id) {
        Movie movie = movieRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with id: " + id));
        return modelMapper.map(movie, MovieResponseDto.class);

    }

    @Override
    public MovieResponseDto getMovieByTitle(String title) {
        Movie movie = movieRepository.findByTitleAndIsDeletedFalse(title)
                .orElseThrow(() -> new MovieNotFoundException("Movie with title " + title + " not found"));
        return modelMapper.map(movie, MovieResponseDto.class);
    }

    @Override
    public List<MovieResponseDto> searchMoviesByTitle(String title) {
//        return movieRepository.findByTitleContainingIgnoreCaseAndIsDeletedFalse(title)
//                .stream()
//                .map(movie -> modelMapper.map(movie, MovieResponseDto.class))
//                .collect(Collectors.toList());
        List<Movie> movies = movieRepository.findByTitleContainingIgnoreCaseAndIsDeletedFalse(title);
        if (movies.isEmpty()) {
            throw new MovieNotFoundException("Movie not found with title " + title);
        } else {
            return movies.stream().map(movie -> modelMapper.map(movie, MovieResponseDto.class)).collect(Collectors.toList());
        }
    }

    @Override
    public List<MovieResponseDto> getWatchedMovies() {

//        return movieRepository.findByIsWatchedAndIsDeletedFalse(true)
//                .stream().map(movie -> modelMapper.map(movie, MovieResponseDto.class))
//                .collect(Collectors.toList());
        List<Movie> movies = movieRepository.findByIsWatchedAndIsDeletedFalse(true);
        if (movies.isEmpty()) {
            throw new MovieNotFoundException("you have not watched any movies");
        } else {
            return movies.stream().map(movie -> modelMapper.map(movie, MovieResponseDto.class))
                    .collect(Collectors.toList());
        }
    }

    @Override
    public List<MovieResponseDto> getMoviesToWatch() {
//        return movieRepository.findByIsWatchedAndIsDeletedFalse(false)
//                .stream().map(movie -> modelMapper.map(movie, MovieResponseDto.class))
//                .collect(Collectors.toList());
        List<Movie> movies = movieRepository.findByIsWatchedAndIsDeletedFalse(false);
        if (movies.isEmpty()) {
            throw new MovieNotFoundException("you dont have any movies to watch");
        } else {
            return movies.stream().map(movie -> modelMapper.map(movie, MovieResponseDto.class))
                    .collect(Collectors.toList());
        }
    }

    @Override
    public MovieResponseDto updateMovie(Long id, MovieDto movieDto) {
        Movie existingMovie = movieRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new MovieNotFoundException("Movie with id " + id + " not found"));
        // Check if title is being changed to one that already exists
        if (!existingMovie.getTitle().equals(movieDto.getTitle())) {
            movieRepository.findByTitleAndIsDeletedFalse(movieDto.getTitle())
                    .ifPresent(m -> {
                        throw new ResourceAlreadyExistsException("Movie with title '" + m.getTitle() + "' already exists");
                    });
        }

        modelMapper.map(movieDto, existingMovie);
        Movie updatedMovie = movieRepository.save(existingMovie);
        return modelMapper.map(updatedMovie, MovieResponseDto.class);
    }

    @Override
    public void deleteMovieById(Long id) {
        Movie existingMovie = movieRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new MovieNotFoundException("Movie with id " + id + " not found"));
        movieRepository.delete(existingMovie);
    }

    @Override
    public List<MovieResponseDto> getMovieByGenre(String genre) {
        return movieRepository.findByGenreAndIsDeletedFalse(genre)
                .stream()
                .map(movie -> modelMapper.map(movie, MovieResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<MovieResponseDto> getMovieByYear(Integer year) {
        return movieRepository.findByReleaseYear(year).stream()
                .map(movie -> modelMapper.map(movie, MovieResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getAllGenres() {
        return movieRepository.findAllGenres();
    }

    @Override
    public MovieResponseDto markAsWatched(Long id) {
        Movie movie = movieRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with id " + id));
        movie.setWatched(true);
        movie.setWatchDate(LocalDate.now());
        Movie updatedMovie = movieRepository.save(movie);
        return modelMapper.map(updatedMovie, MovieResponseDto.class);
    }

    @Override
    public List<MovieResponseDto> uploadMovies(MultipartFile uploadMovies) {
        return List.of();
    }

    @Override
    public List<MovieResponseDto> getMoviesByLanguage(String language) {
        return movieRepository.findByLanguage(language).stream()
                .map(movie->modelMapper.map(movie,MovieResponseDto.class))
                .collect(Collectors.toList());
    }
}
