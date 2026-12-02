package pl.cinemahub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Konfiguracja bezpieczeństwa aplikacji Spring Boot oparta o Spring Security.
 * Definiuje reguły autoryzacji dla endpointów REST, wyłącza CSRF dla API bezstanowego/HTTP Basic
 * oraz rejestruje enkoder haseł BCrypt.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    /**
     * Konfiguruje łańcuch filtrów bezpieczeństwa SecurityFilterChain.
     * Odczyt filmów i sal (GET) jest publiczny, operacje modyfikujące (POST, PUT, DELETE)
     * wymagają roli ADMIN, a pozostałe żądania wymagają uwierzytelnienia.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                //wyłąćzenie ochrony CSRF
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Publiczny dostęp do odczytu listy i szczegółów filmów oraz sal
                        .requestMatchers(HttpMethod.GET, "/api/filmy/**", "/api/sale/**").permitAll()
                        // Tworzenie, edycja i usuwanie zasobów dostępne wyłącznie dla użytkowników z rolą ADMIN
                        .requestMatchers(HttpMethod.POST, "/api/filmy/**", "/api/sale/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/filmy/**", "/api/sale/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/filmy/**", "/api/sale/**").hasRole("ADMIN")

                        // Każde inne żądanie wymaga zalogowanego użytkownika
                        .anyRequest().authenticated()
                )
                // Włączenie uwierzytelniania HTTP Basic
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    /**
     * Rejestruje bean PasswordEncoder wykorzystujący algorytm BCrypt
     * do bezpiecznego hashowania i weryfikacji haseł użytkowników.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
