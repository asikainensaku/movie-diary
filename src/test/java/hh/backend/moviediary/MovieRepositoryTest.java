package hh.backend.moviediary;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import hh.backend.moviediary.domain.Genre;
import hh.backend.moviediary.domain.GenreRepository;
import hh.backend.moviediary.domain.Movie;
import hh.backend.moviediary.domain.MovieRepository;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class MovieRepositoryTest {

    @Test
    public void saveMovie() {

        Genre genre = new Genre("Sci-Fi");
        genre = genreRepository.save(genre);

        Movie movie = new Movie(
                "Interstellar",
                "Christopher Nolan",
                2014,
                java.time.LocalDate.of(2026, 11, 10),
                5,
                "Amazing movie!",
                genre);

        movieRepository.save(movie);

        assertThat(movie.getId()).isNotNull();
    }

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private GenreRepository genreRepository;
}
