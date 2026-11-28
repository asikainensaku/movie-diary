package hh.backend.moviediary.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hh.backend.moviediary.domain.Movie;
import hh.backend.moviediary.domain.MovieRepository;

@RestController
@RequestMapping("/movies")
public class MovieRestController {

    private MovieRepository movieRepository;

    public MovieRestController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @GetMapping
    public List<Movie> movieListRest() {
        return (List<Movie>) movieRepository.findAll();
    }

    @GetMapping("/{id}")
    public Movie findMovieRest(@PathVariable("id") Long movieLong) {
        return movieRepository.findById(movieLong).get();
    }
}
