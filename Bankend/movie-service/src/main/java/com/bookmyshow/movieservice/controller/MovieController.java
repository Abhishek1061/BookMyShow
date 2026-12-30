package com.bookmyshow.movieservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyshow.movieservice.dto.ShowResponse;
import com.bookmyshow.movieservice.entity.Movie;
import com.bookmyshow.movieservice.service.MovieService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public List<Movie> getMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public Movie getMovie(@PathVariable Long id) {
        return movieService.getMovie(id);
    }

    @GetMapping("/{movieId}/shows")
    public List<ShowResponse> getShows(@PathVariable Long movieId) {
        return movieService.getShowsForMovie(movieId);
    }

    @GetMapping("/shows/{showId}")
    public ShowResponse getShow(@PathVariable Long showId) {
        return movieService.getShow(showId);
    }

    @GetMapping("/search/shows")
    public List<ShowResponse> searchShows(@RequestParam(required = false) String city, @RequestParam(required = false) String genre) {
        return movieService.searchShows(city, genre);
    }
    


    
}
