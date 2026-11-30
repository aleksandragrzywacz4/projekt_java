package pl.cinemahub.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pl.cinemahub.model.User;
import pl.cinemahub.repository.UserRepository;

import java.util.Collections;

/**
 * Implementacja UserDetailsService integrująca bazę użytkowników aplikacji
 * z mechanizmem uwierzytelniania i autoryzacji Spring Security.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService{
    private UserRepository userRepository;

    /**
     * Wstrzykuje repozytorium użytkowników przez konstruktor.
     */
    public CustomUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    /**
     * Pobiera użytkownika z bazy po loginie, normalizuje rolę do formatu ROLE_...
     * i zwraca obiekt UserDetails wykorzystywany przez Spring Security do weryfikacji hasła i uprawnień.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        // Pobranie encji użytkownika z bazy danych lub rzucenie wyjątku przy braku konta
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Nie znaleziono użytkownika: " + username));

        // Normalizacja nazwy roli do konwencji wymaganej przez Spring Security (prefiks ROLE_)
        String role = user.getRole().trim().toUpperCase();
        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }

        System.out.println("LOGOWANIE: Znaleziono użytkownika: " + user.getUsername() + " z rolą: " + role);

        // Zwrócenie obiektu UserDetails z loginem, zahashowanym hasłem i listą uprawnień
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(role))
        );
    }

}
