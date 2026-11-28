package hh.backend.moviediary.web;

import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import hh.backend.moviediary.domain.Movie;

import hh.backend.moviediary.domain.MovieRepository;
import jakarta.validation.Valid;
import hh.backend.moviediary.domain.GenreRepository;

@Controller
public class MovieController {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;

    public MovieController(MovieRepository movieRepository, GenreRepository genreRepository) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
    }

    @GetMapping("/moviediary")
    public String moviediary() {
        return "moviediary"; // moviediary.html
    }

    @GetMapping("/movielist")
    public String movielist(Model model) {
        model.addAttribute("movies", movieRepository.findAll());
        return "movielist"; // movielist.html
    }

    @Secured("ADMIN")
    @GetMapping("/add")
    public String addMovie(Model model) {
        model.addAttribute("movie", new Movie());
        model.addAttribute("genres", genreRepository.findAll());
        return "addmovie"; // addmovie.html
    }

    @Secured("ADMIN")
    @PostMapping("/save")
    public String saveMovie(@Valid Movie movie, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("genres", genreRepository.findAll());

            if (movie.getId() == null) {
                return "addmovie";
            } else {
                return "editmovie";
            }

        }
        if (movie.getGenre() != null) {
            movie.setGenre(
                    genreRepository.findById(movie.getGenre().getId()).get());
        }

        movieRepository.save(movie);
        return "redirect:/movielist";
    }

    @Secured("ADMIN")
    @GetMapping("/delete/{id}")
    public String deleteMovie(@PathVariable("id") Long id) {
        movieRepository.deleteById(id);
        return "redirect:/movielist";
    }

    @Secured("ADMIN")
    @GetMapping("/edit/{id}")
    public String editMovie(@PathVariable("id") Long id, Model model) {
        model.addAttribute("movie", movieRepository.findById(id).get());
        model.addAttribute("genres", genreRepository.findAll());
        return "editmovie"; // editmovie.html
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // login.html
    }
}
