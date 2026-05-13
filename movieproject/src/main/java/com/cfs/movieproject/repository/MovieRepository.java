package com.cfs.movieproject.repository;

import com.cfs.movieproject.model.Movie;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class MovieRepository {
    private final Map<Long, Movie> movieDB = new HashMap<>();
    public MovieRepository() {
        System.out.println(" default MovieRepository");
    }
    @PostConstruct
    public void loadmovie(){
        System.out.println("loading Dummy Data");
        movieDB.put(1L,new Movie(1L,"kgf","Action",2022,9.8,"hindi"));
        movieDB.put(2L,new Movie(2L,"3idiots","Comedy",2009,9.5,"hindi"));
        movieDB.put(3L,new Movie(3L,"Dhurandhar","action",2025,9.5,"hindi"));
        movieDB.put(4L,new Movie(4L,"Avengers","Action",2012,9.5,"english"));
        movieDB.put(5L,new Movie(5L,"The Dark Knight","Action",2008,9.0,"english"));
        movieDB.put(6L,new Movie(6L,"Inception","Sci-fi",2010,8.8,"english"));
    }

    public List<Movie> getMovies() {
        return new ArrayList<>(movieDB.values());

    }
    public Movie getMovie(Long id) {
        return movieDB.get(id);
    }

    public Movie saveMovie(Movie movie) {
        movieDB.put(movie.getId(), movie);
        return movie;
    }

    public List<Movie> searchByname(String name) {
        return movieDB.values()
                .stream()
                .filter(movie-> movie.getName()!=null&&movie.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toUnmodifiableList());
    }


}
