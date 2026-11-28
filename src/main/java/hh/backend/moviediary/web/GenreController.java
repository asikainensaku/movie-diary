package hh.backend.moviediary.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import hh.backend.moviediary.domain.GenreRepository;

@Controller
public class GenreController {

    private final GenreRepository genreRepository;

    public GenreController(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    @GetMapping("/genres")
    public String genres(Model model) {
        model.addAttribute("genres", genreRepository.findAll());
        return "genres"; // genres.html
    }

    @GetMapping("/addgenre")
    public String addGenre() {
        return "addgenre"; // addgenre.html
    }
}
