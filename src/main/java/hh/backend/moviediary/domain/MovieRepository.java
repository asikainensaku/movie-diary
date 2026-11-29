package hh.backend.moviediary.domain;

import org.springframework.data.repository.CrudRepository;

public interface MovieRepository extends CrudRepository<Movie, Long> {

    boolean existsByGenre_Id(Long genreId);

}
