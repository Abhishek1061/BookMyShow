package com.bookmyshow.movieservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.bookmyshow.movieservice.dto.ShowResponse;
import com.bookmyshow.movieservice.entity.Movie;
import com.bookmyshow.movieservice.entity.Show;
import com.bookmyshow.movieservice.exception.ApiException;
import com.bookmyshow.movieservice.repository.MovieRepository;
import com.bookmyshow.movieservice.repository.ShowRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;

    @Cacheable("movies")
    public List<Movie> getAllMovies() {
        log.info("Fetching all movies");
        return movieRepository.findAll();
    }

    public Movie getMovie(Long id) {
        log.info("Fetching movie with ID: {}", id);
        return movieRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Movie not found with ID: " + id));
    }

    @Cacheable(value = "movieShows", key = "#movieId")
    public List<ShowResponse> getShowsForMovie(Long movieId) {
       return new ArrayList<>(showRepository.findByMovieIdOrderByShowTime(movieId)
                .stream().map(this::mapToShowResponse).toList());        
    }

     public List<ShowResponse> searchShows(String city, String genre) {
        String normalizedCity =  normalizeFilter(city);
        String normalizeGenre =  normalizeFilter(genre);

        return showRepository.searchShows(normalizedCity, normalizeGenre)
                .stream().map(this::mapToShowResponse).toList();

    }
 
    private String normalizeFilter(String value){
        return value ==  null || value.isBlank() ? null : value.trim();

    }

    private ShowResponse mapToShowResponse(Show show) {
        ShowResponse response = new ShowResponse();
        response.setShowId(show.getId());
        response.setMovieId(show.getMovie().getId());
        response.setMovieTitle(show.getMovie().getTitle());
        response.setGenre(show.getMovie().getGenre());
        response.setTheatreName(show.getTheatres().getName());
        response.setCity(show.getTheatres().getCity());
        response.setTheatreLocality(show.getTheatres().getLocality());
        response.setTheatreAddress(show.getTheatres().getAddress());
        response.setShowTime(show.getShowTime().toString());
        response.setPrice(show.getPrice()); // Set the price
        return response;
    } 
    
    public ShowResponse getShow(Long showId) {
        return showRepository.findById(showId)
                .map(this::mapToShowResponse)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Movie not found: " + showId));
    }

   
}
