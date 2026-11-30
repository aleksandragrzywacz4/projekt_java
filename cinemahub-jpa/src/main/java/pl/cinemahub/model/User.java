package pl.cinemahub.model;

import jakarta.persistence.*;

/**
 * Encja JPA mapująca tabelę users w bazie danych.
 * Przechowuje dane konta użytkownika (login, zahashowane hasło oraz rolę) wykorzystywane przez Spring Security.
 */
@Entity
@Table(name = "users")
public class User {

    // Klucz główny generowany automatycznie przez bazę danych
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Unikalna nazwa użytkownika (login), wymagana w bazie danych
    @Column(unique = true, nullable = false)
    private String username;

    // Zahashowane hasło użytkownika (np. BCrypt) – nie przechowujemy hasła jawnego
    @Column(nullable = false)
    private String password;

    // Rola użytkownika w systemie (np. USER, ADMIN) wykorzystywana do autoryzacji
    @Column(nullable = false)
    private String role;

    // Konstruktor bezargumentowy wymagany przez JPA/Hibernate
    public User(){

    }

    /**
     * Konstruktor tworzący użytkownika na podstawie loginu, hasła oraz roli.
     */
    public User(String username, String password, String role){
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
