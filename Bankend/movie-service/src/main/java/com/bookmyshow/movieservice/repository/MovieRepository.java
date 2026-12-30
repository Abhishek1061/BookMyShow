package com.bookmyshow.movieservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookmyshow.movieservice.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    
}
