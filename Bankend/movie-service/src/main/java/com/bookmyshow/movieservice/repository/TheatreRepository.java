package com.bookmyshow.movieservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyshow.movieservice.entity.Theatre;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {

    
}
