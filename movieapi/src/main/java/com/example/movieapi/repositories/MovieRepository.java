package com.example.movieapi.repositories;

import com.example.movieapi.entites.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//Movie because this is for movies
//Long because the primary key in Movies is a Long
//CRUD functions are written for you by default
@Repository
public interface MovieRepository extends JpaRepository<Movie, Long>{
    //SELECT *FROM movies WHERE title LIKE '%BATMAN%'
    List<Movie> findByTitleContainingIgnoreCase(String title);

}
