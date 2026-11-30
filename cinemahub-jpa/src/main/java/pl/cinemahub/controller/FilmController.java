package pl.cinemahub.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.cinemahub.model.Film;
import pl.cinemahub.service.FilmService;

import java.util.List;

/**
 * Kontroler REST obsługujący operacje CRUD dla zasobu filmów.
 * Deleguje logikę biznesową do warstwy FilmService.
 */
@RestController
@RequestMapping("/api/filmy")
public class FilmController {
    private final FilmService filmService;

    /**
     * Wstrzykuje zależność FilmService przez konstruktor (zgodnie z zasadą odwrócenia zależności).
     */
    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    /**
     * Pobiera listę wszystkich filmów.
     */
    @GetMapping
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }

    /**
     * Pobiera pojedynczy film po identyfikatorze lub zwraca HTTP 404, gdy nie istnieje.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Film> getFilmById(@PathVariable Long id) {
        return filmService.getFilmById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Tworzy i zapisuje nowy film na podstawie danych przesłanych w ciele żądania.
     */
    @PostMapping
    public Film createFilm(@RequestBody Film film) {
        return filmService.saveFilm(film);
    }

    /**
     * Aktualizuje istniejący film o podanym id; zwraca HTTP 404, jeśli rekord nie został znaleziony.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Film> updateFilm(@PathVariable Long id, @RequestBody Film filmDetails) {
        try {
            Film updatedFilm = filmService.updateFilm(id, filmDetails);
            return ResponseEntity.ok(updatedFilm);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Usuwa film o podanym id i zwraca status HTTP 204.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFilm(@PathVariable Long id) {
        filmService.deleteFilm(id);
        return ResponseEntity.noContent().build();
    }
}
