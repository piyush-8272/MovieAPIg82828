package com.cfs.movieproject.Service;

import com.cfs.movieproject.model.Movie;
import com.cfs.movieproject.repository.MovieRepository;

import java.util.List;

@org.springframework.stereotype.Service

public class Service {
private final MovieRepository movieRepository;

    public Service(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
}
    public List<Movie> getAllMovies()
    {
        return movieRepository.getMovies();
    }
    public Movie getMovie(String id) {
        return movieRepository.getMovie(Long.parseLong(id));
    }
    public Movie addMovie(Movie movie) {
        return movieRepository.saveMovie(movie);
    }

    public List<Movie> searchByName(String name) {
        return movieRepository.searchByname(name);
    }



}


