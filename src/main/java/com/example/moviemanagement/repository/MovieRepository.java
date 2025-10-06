package com.example.moviemanagement.repository;

import com.example.moviemanagement.dto.MovieResponseDto;
import com.example.moviemanagement.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long> {
    Optional<Movie> findByTitleAndIsDeletedFalse(String title);

    List<Movie> findAllByIsDeletedFalse();

    Optional<Movie> findByIdAndIsDeletedFalse(Long id);

    List<Movie> findByTitleContainingIgnoreCaseAndIsDeletedFalse(String title);

    List<Movie> findByIsWatchedAndIsDeletedFalse(boolean isWatched);

    List<Movie> findByGenreAndIsDeletedFalse(String genre);

    List<Movie> findByReleaseYear(Integer year);

//    List<String> findByGenreIgnoreCaseAndIsDeletedFalse();

    @Query("select distinct m.genre from Movie m where m.isDeleted = false")
    List<String> findAllGenres();

    List<Movie> findByLanguage(String language);
}
