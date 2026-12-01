package pl.cinemahub.service;

import org.springframework.stereotype.Service;
import pl.cinemahub.model.Film;
import pl.cinemahub.repository.FilmRepository;

import java.util.List;
import java.util.Optional;

/**
 * Warstwa obsługi filmów korzystająca z repozytorium JPA. W Lab 9 rozszerzona
 * o zliczanie, sprawdzanie istnienia i filtrowanie filmów, aby umożliwić testowanie
 * poprawnych danych, wartości granicznych i błędnych argumentów.
 */
@Service
public class FilmService {
    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository){
        this.filmRepository = filmRepository;
    }
    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    public Optional<Film> getFilmById(Long id) {
        return filmRepository.findById(id);
    }

    public Film saveFilm(Film film) {
        return filmRepository.save(film);
    }

    public Film updateFilm(Long id, Film filmDetails) {
        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono filmu o id: " + id));

        film.setTytul(filmDetails.getTytul());
        film.setGatunek(filmDetails.getGatunek());
        film.setCzasTrwaniaMinuty(filmDetails.getCzasTrwaniaMinuty());
        film.setAktywny(filmDetails.isAktywny());

        return filmRepository.save(film);
    }

    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }


    public long countFilms() {
        return filmRepository.count();
    }

    public boolean filmExists(Long id) {
        if (id == null || id <= 0) {
            return false;
        }

        return filmRepository.existsById(id);
    }

    public List<Film> getActiveFilms() {
        return filmRepository.findAll().stream()
                .filter(Film::isAktywny)
                .toList();
    }

    public List<Film> getFilmsByGenre(String gatunek) {
        if (gatunek == null || gatunek.isBlank()) {
            throw new IllegalArgumentException("Gatunek nie może być pusty");
        }

        return filmRepository.findAll().stream()
                .filter(film -> film.getGatunek() != null)
                .filter(film -> film.getGatunek().equalsIgnoreCase(gatunek.trim()))
                .toList();
    }

    /**
     * @param minuty nieujemny próg czasu; filmy o dokładnie tej długości są pomijane
     */
    public List<Film> getFilmsLongerThan(int minuty) {
        if (minuty < 0) {
            throw new IllegalArgumentException("Czas nie może być ujemny");
        }

        return filmRepository.findAll().stream()
                .filter(film -> film.getCzasTrwaniaMinuty() > minuty)
                .toList();
    }

}
