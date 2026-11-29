package hh.backend.moviediary.web;

import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import hh.backend.moviediary.domain.Genre;
import hh.backend.moviediary.domain.GenreRepository;
import hh.backend.moviediary.domain.MovieRepository;
import jakarta.validation.Valid;

@Controller
public class GenreController {

    private final GenreRepository genreRepository;

    private final MovieRepository movieRepository;

    public GenreController(GenreRepository genreRepository, MovieRepository movieRepository) {
        this.genreRepository = genreRepository;
        this.movieRepository = movieRepository;
    }

    @GetMapping("/genres")
    public String genres(Model model) {
        model.addAttribute("genres", genreRepository.findAll());
        return "genres"; // genres.html
    }

    @GetMapping("/addgenre")
    public String addGenre(Model model) {
        model.addAttribute("genre", new Genre());
        return "addgenre"; // addgenre.html
    }

    @PostMapping("/savegenre")
    public String saveGenre(@Valid Genre genre, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            return "addgenre";
        }

        genreRepository.save(genre);
        return "redirect:/genres";

    }

    @Secured("ADMIN")
    @PostMapping("/deletegenre/{id}")
    public String deleteGenre(@PathVariable Long id, RedirectAttributes redirectAttributes) {

        if (movieRepository.existsByGenre_Id(id)) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Cannot delete genre because it is used by a movie.");
            return "redirect:/genres";
        }

        genreRepository.deleteById(id);
        return "redirect:/genres";
    }
}
