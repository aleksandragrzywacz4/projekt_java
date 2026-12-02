package pl.cinemahub;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import org.springframework.security.crypto.password.PasswordEncoder;
import pl.cinemahub.model.Film;
import pl.cinemahub.model.Sala;
import pl.cinemahub.model.User;
import pl.cinemahub.repository.FilmRepository;
import pl.cinemahub.repository.SalaRepository;
import pl.cinemahub.repository.UserRepository;

/**
 * Główna klasa aplikacji Spring Boot dla projektu CinemaHub.
 * Uruchamia kontekst aplikacji oraz rejestruje startowe beany CommandLineRunner
 * do testowania operacji JPA/Hibernate oraz inicjalizacji konta administratora.
 */
@SpringBootApplication
public class CinemahubJpaApplication {

	/**
	 * Punkt wejścia aplikacji Spring Boot.
	 */
	public static void main(String[] args) {
		SpringApplication.run(CinemahubJpaApplication.class, args);
	}

	/**
	 * Runner startowy weryfikujący podstawowe operacje zapisu i odczytu encji
	 * Film oraz Sala za pomocą repozytoriów JPA.
	 */
	@Bean
	CommandLineRunner testJpaCrud(
			FilmRepository filmRepository,
			SalaRepository salaRepository) {

		return args -> {
			System.out.println("TEST");

			// Zapis przykładowego filmu (identyfikator nadaje baza danych)
			Film film = new Film(null, "Film", "Sci-Fi", 135, true);
			filmRepository.save(film);

			// Zapis przykładowej sali kinowej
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
	/**
	 * Runner inicjalizujący konto użytkownika admin w bazie danych przy starcie,
	 * jeśli konto o takim loginie jeszcze nie istnieje (hasło jest hashowane przez PasswordEncoder).
	 */
	@Bean
	CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (userRepository.findByUsername("admin").isEmpty()) {
				User admin = new User("admin", passwordEncoder.encode("admin123"), "ADMIN");
				userRepository.save(admin);
				System.out.println("Dodano użytkownika admin do bazy z zahaszowanym hasłem");
			}
		};
	}

}
