package pl.cinemahub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.cinemahub.model.Film;

/**
 * Repozytorium Spring Data JPA dla encji Film.
 */
@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
}