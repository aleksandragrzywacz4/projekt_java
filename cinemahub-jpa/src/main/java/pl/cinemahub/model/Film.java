package pl.cinemahub.model;

import jakarta.persistence.*;

/**
 * Encja JPA mapująca tabelę filmy w bazie danych.
 * Reprezentuje pojedynczy film dostępny w repertuarze CinemaHub.
 */
@Entity
@Table(name = "filmy")
public class Film {
    // Klucz główny generowany automatycznie przez bazę danych
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tytuł filmu jest polem obowiązkowym
    @Column(nullable = false)
    private String tytul;

    private String gatunek;

    // Jawne mapowanie nazwy kolumny w bazie danych
    @Column(name = "czas_trwania_minuty")
    private int czasTrwaniaMinuty;

    private boolean aktywny;

    // Bezargumentowy konstruktor wymagany przez specyfikację JPA/Hibernate
    public Film() {
    }

     //Konstruktor pełny inicjalizujący wszystkie pola encji filmu.
    public Film(Long id, String tytul, String gatunek, int czasTrwaniaMinuty, boolean aktywny) {
        this.id = id;
        this.tytul = tytul;
        this.gatunek = gatunek;
        this.czasTrwaniaMinuty = czasTrwaniaMinuty;
        this.aktywny = aktywny;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTytul() { return tytul; }
    public void setTytul(String tytul) { this.tytul = tytul; }

    public String getGatunek() { return gatunek; }
    public void setGatunek(String gatunek) { this.gatunek = gatunek; }

    public int getCzasTrwaniaMinuty() { return czasTrwaniaMinuty; }
    public void setCzasTrwaniaMinuty(int czasTrwaniaMinuty) { this.czasTrwaniaMinuty = czasTrwaniaMinuty; }

    public boolean isAktywny() { return aktywny; }
    public void setAktywny(boolean aktywny) { this.aktywny = aktywny; }

    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", tytul='" + tytul + '\'' +
                ", gatunek='" + gatunek + '\'' +
                ", czasTrwaniaMinuty=" + czasTrwaniaMinuty +
                ", aktywny=" + aktywny +
                '}';
    }
}
