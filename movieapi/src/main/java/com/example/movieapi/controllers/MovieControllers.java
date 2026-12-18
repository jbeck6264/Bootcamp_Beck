package com.example.movieapi.controllers;

import com.example.movieapi.entites.Movie;
import com.example.movieapi.services.MovieService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieControllers {
    //Dependency Injection
    @Autowired
    private MovieService movieService;

    //GET /api/movies
    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies(){
        List<Movie> movies = movieService.getAllMovies();

        return new ResponseEntity<>(movies, HttpStatus.OK);
    }
    //GET /api/movies/id
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        var movie = movieService.getMovieById(id);

        if (movie.isPresent()) {
            return new ResponseEntity<>(movie.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
        boolean deleteSuccessful = movieService.delete(id);

        if (deleteSuccessful) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);

        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
        @PostMapping
            public ResponseEntity<Movie> createMovie(@RequestBody @Valid Movie newMovie) {
            Movie movie = movieService.create(newMovie);

            return new ResponseEntity<>(movie, HttpStatus.CREATED);

    }
}
