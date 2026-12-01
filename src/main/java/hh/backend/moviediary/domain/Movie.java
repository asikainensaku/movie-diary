package hh.backend.moviediary.domain;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import jakarta.validation.constraints.*;

@Entity
public class Movie {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String director;

    @NotNull(message = "must not be blank")
    private Integer releaseYear;

    @NotNull(message = "must not be blank")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate watchedDate;

    @NotNull(message = "must not be blank")
    @Min(0)
    @Max(5)
    private Integer rating;

    private String review;

    @NotNull(message = "must not be blank")
    @ManyToOne
    @JsonIgnoreProperties("movies")
    private Genre genre;

    public Movie(String title, String director, int releaseYear, LocalDate watchedDate, int rating, String review,
            Genre genre) {

        this.title = title;
        this.director = director;
        this.releaseYear = releaseYear;
        this.watchedDate = watchedDate;
        this.rating = rating;
        this.review = review;
        this.genre = genre;
    }

    public Movie() {

    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setWatchedDate(LocalDate watchedDate) {
        this.watchedDate = watchedDate;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public LocalDate getWatchedDate() {
        return watchedDate;
    }

    public Integer getRating() {
        return rating;
    }

    public String getReview() {
        return review;
    }

    public Genre getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return "Movie [id=" + id + ", title=" + title + ", director=" + director + ", releaseYear=" + releaseYear
                + ", watchedDate=" + watchedDate + ", rating=" + rating + ", review=" + review + "]";
    }

}
