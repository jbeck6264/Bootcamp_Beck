package com.example.movieapi.services;


import com.example.movieapi.entites.Movie;
import com.example.movieapi.repositories.MovieRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    //Services uses the repository, so the repository is dependency
    //Dependency injection
    @Autowired
    MovieRepository movieRepository;

    public List<Movie> getAllMovies(){
        List<Movie> movies = movieRepository.findAll();

        return movies;
    }
    //Get movie b ID
    public Optional<Movie> getMovieById(Long id){
        var movie = movieRepository.findById(id);

        return movie;
    }
    public boolean delete(Long id){
        var movieToDelete = movieRepository.findById(id);

        //IsEmpty means we didnt fint it
        if (movieToDelete.isEmpty()){
            return false;
        }
        movieRepository.delete(movieToDelete.get());
        return true;
    }

    public Movie create(Movie movie){
        Movie newMovie = movieRepository.save(movie);
        return newMovie;
    }

    public Movie update(Long id, Movie movie){
        Optional<Movie> updateMovie = movieRepository.findById(id);

        if(updateMovie.isEmpty()){
            return null;

        }
        Movie  movieToUpdate = updateMovie.get();

        movieToUpdate.setTitle(movie.getTitle());
        movieToUpdate.setSynopsis(movie.getSynopsis());
        movieToUpdate.setRating(movie.getRating());
        movieToUpdate.setRunTimeInMinutes(movie.getRunTimeInMinutes());
        movieToUpdate.setLanguage(movie.getLanguage());

        movieRepository.save(movieToUpdate);
        return movieToUpdate;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@RequestBody @Valid Movie updateMovie, @PathVariable Long id){

        if(updateMovie == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return new ResponseEntity<>(updateMovie, HttpStatus.OK);
            
        }
    }
}
