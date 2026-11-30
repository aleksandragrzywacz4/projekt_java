package pl.cinemahub;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import pl.cinemahub.model.Film;
import pl.cinemahub.model.Sala;
import pl.cinemahub.repository.FilmRepository;
import pl.cinemahub.repository.SalaRepository;

/**
 * Główna klasa aplikacji Spring Boot dla modułu JPA/Hibernate w projekcie CinemaHub.
 * Zawiera również prosty runner startowy weryfikujący zapis i odczyt encji w bazie danych.
 */
@SpringBootApplication
public class CinemahubJpaApplication {
	/**
	 * Punkt wejścia aplikacji – uruchamia kontekst Spring Boota.
	 */
	public static void main(String[] args) {
		SpringApplication.run(CinemahubJpaApplication.class, args);
	}

	/**
	 * Bean wykonywany automatycznie po starcie aplikacji.
	 * Testuje podstawowe operacje zapisu i pobierania danych dla encji Film i Sala.
	 */
	@Bean
	CommandLineRunner testJpaCrud(
			FilmRepository filmRepository,
			SalaRepository salaRepository) {

		return args -> {
			System.out.println("TEST");

			// Utworzenie i zapis przykładowego filmu (id ustawione na null, aby baza wygenerowała je automatycznie)
			Film film = new Film(null, "Film", "Sci-Fi", 135, true);
			filmRepository.save(film);

			// Utworzenie i zapis przykładowej sali kinowej
			Sala sala = new Sala(null, "Sala Kino", 80, true);
			salaRepository.save(sala);

			// Pobranie i wypisanie wszystkich rekordów z tabeli filmów
			System.out.println("Wszystkie filmy w bazie:");
			filmRepository.findAll().forEach(System.out::println);

			// Pobranie i wypisanie wszystkich rekordów z tabeli sal
			System.out.println("Wszystkie sale w bazie:");
			salaRepository.findAll().forEach(System.out::println);
		};
	}

}
