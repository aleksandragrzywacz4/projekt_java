package pl.cinemahub.service;

import org.springframework.stereotype.Service;
import pl.cinemahub.model.Film;
import pl.cinemahub.repository.FilmRepository;

import java.util.List;
import java.util.Optional;

/**
 * Warstwa logiki biznesowej odpowiedzialna za zarządzanie filmami.
 * Oddziela kontroler od bezpośredniego dostępu do FilmRepository.
 */
@Service
public class FilmService {
    private final FilmRepository filmRepository;

    /**
     * Wstrzykuje repozytorium filmów przez konstruktor.
     */
    public FilmService(FilmRepository filmRepository){
        this.filmRepository = filmRepository;
    }

    /**
     * Zwraca listę wszystkich filmów zapisanych w bazie danych.
     */
    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    /**
     * Wyszukuje film po jego identyfikatorze.
     */
    public Optional<Film> getFilmById(Long id) {
        return filmRepository.findById(id);
    }

    /**
     * Zapisuje nowy lub zaktualizowany obiekt filmu w bazie danych.
     */
    public Film saveFilm(Film film) {
        return filmRepository.save(film);
    }

    /**
     * Aktualizuje dane istniejącego filmu o podanym id; rzuca RuntimeException, gdy film nie istnieje.
     */
    public Film updateFilm(Long id, Film filmDetails) {
        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono filmu o id: " + id));

        film.setTytul(filmDetails.getTytul());
        film.setGatunek(filmDetails.getGatunek());
        film.setCzasTrwaniaMinuty(filmDetails.getCzasTrwaniaMinuty());
        film.setAktywny(filmDetails.isAktywny());

        return filmRepository.save(film);
    }

    /**
     * Usuwa film o wskazanym id z bazy danych.
     */
    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }
}
