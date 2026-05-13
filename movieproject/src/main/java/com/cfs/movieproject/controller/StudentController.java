package com.cfs.movieproject.controller;

import com.cfs.movieproject.Service.Service;
import com.cfs.movieproject.model.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController//Rest controller is part of controller + response body
//what is rest? interact with server by http method
@RequestMapping ("/movie")
public class StudentController {
    @Autowired
    private Service service;

    // GET all movies
    @GetMapping
    public List<Movie> getAllMovies() {
        return service.getAllMovies();
    }

    // GET single movie by id
    @GetMapping("/{id}")
    public Movie getMovie(@PathVariable Long id) {
        return service.getMovie(id.toString());
    }

    // POST add a new movie
    @PostMapping("/add")
    public Movie addMovie(@RequestBody Movie movie) {
        return service.addMovie(movie);
    }

}
